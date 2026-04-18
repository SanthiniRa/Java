@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping("/{studentId}")
    public String getCourse(@PathVariable Long studentId) {
        return service.getCourseDetails(studentId);
    }
}