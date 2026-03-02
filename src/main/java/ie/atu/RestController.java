package ie.atu;

@org.springframework.web.bind.annotation.RestController
public class RestController {

    private final RestController bookingController;

    public RestController(RestController bookingController){
        this.bookingController = bookingController;
    }


}
