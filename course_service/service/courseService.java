@Service
public class CourseService {

    private final RestTemplate restTemplate;

    public CourseService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String getCourseDetails(Long studentId) {
        String url = "http://localhost:8081/students/" + studentId;

        Student student = restTemplate.getForObject(url, Student.class);

        return "Course assigned to: " + student.getName();
    }
}