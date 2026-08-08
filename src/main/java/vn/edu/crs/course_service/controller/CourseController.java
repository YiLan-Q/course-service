package vn.edu.crs.course_service.controller;

import vn.edu.crs.course_service.dto.CourseDTO;
import vn.edu.crs.course_service.service.CourseService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    // GET /courses
    @GetMapping
    public List<CourseDTO> getAll() {

        return courseService.getAll();
    }

    // GET /courses/{id}
    @GetMapping("/{id}")
    public CourseDTO getById(@PathVariable Long id) {

        return courseService.getById(id);
    }

    // POST /courses
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseDTO create(
            @Valid @RequestBody CourseDTO dto) {

        return courseService.create(dto);
    }

    // PUT /courses/{id}
    @PutMapping("/{id}")
    public CourseDTO update(
            @PathVariable Long id,
            @Valid @RequestBody CourseDTO dto) {

        return courseService.update(id, dto);
    }

    // DELETE /courses/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {

        courseService.delete(id);
    }
}