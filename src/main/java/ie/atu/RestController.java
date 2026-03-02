package ie.atu;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@org.springframework.web.bind.annotation.RestController
public class RestController {

    private final RestController restController;

    public RestController(RestController bookingController){
        this.restController = bookingController;
    }


    @PostMapping("/newBooking")
    public ResponseEntity<String> newBooking(@Validated @RequestParam String Booking){
        String saved = restController.newBooking(Booking);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/bookingID")
    public String Booking(@PathVariable String bookingId){
        return bookingId;
    }

    @GetMapping("/getRoom")
    public int Room(@PathVariable int roomNumber){
        if (roomNumber >100){
           return Integer.parseInt("Room number not less than 100: " + roomNumber);

        }
        return roomNumber;
    }

    @GetMapping("/studentEmail")
    public String StudentEmail(@RequestParam String studentEmail){
        return "Student email: " + studentEmail;
    }

    @GetMapping("/bookingDate")
    public String BookingDate(@RequestParam String bookingDate){
        return "Booking date: " + bookingDate;
    }


}
