package com.example.booking;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController 
@RequestMapping("/bookings")
public class BookingController {
    public final List<Booking> bookings=new ArrayList<>();
    private int nextId=1;

    @GetMapping
    public List<Booking> all(){
        return bookings;
    }
    @PostMapping
    public Booking create(@RequestBody Booking b) {
        b.setId(nextId++);
        bookings.add(b);
        return b;
    }
    @GetMapping("/{id}")
    public Booking getById(@PathVariable int id){
        for(Booking b:bookings){
                if(b.getId()==id){
                    return b;
                }
            }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found");
        }
    }   
