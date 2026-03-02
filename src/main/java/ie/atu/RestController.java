package ie.atu;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@org.springframework.web.bind.annotation.RestController
public class RestController {

    private final RestController bookingController;

    public RestController(RestController bookingController){
        this.bookingController = bookingController;
    }

    @GetMapping("/bookingID")
    public String getBooking(@PathVariable String bookingId){
        return bookingId;
    }

    @GetMapping("/getRoom")
    public int getRoom(@PathVariable int roomNumber){
        return roomNumber;
    }

    @GetMapping("/studentEmail")
    public String getStudentEmail(@RequestParam String studentEmail){
        return "Student email: " + studentEmail;
    }

    @GetMapping("/bookingDate")
    public String getBookingDate(@RequestParam String bookingDate){
        return "Booking date: " + bookingDate;
    }


}
