package com.springbooteventsystem.event.Controller;

import com.springbooteventsystem.event.Api.ApiResponse;
import com.springbooteventsystem.event.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {
    ArrayList<Event>events=new ArrayList<>();
    @GetMapping("/get")
    public ArrayList<Event>getEvents(){
        return events;
    }
    @PostMapping("/add")
    public ApiResponse addEvent(@RequestBody Event event){
        events.add(event);
        return new ApiResponse("event added");
    }
    @PutMapping("/update/{index}")
    public ApiResponse upDate(@PathVariable int index ,@RequestBody Event event){
        if (index>=0 && index<events.size()){
            events.add(event);
            return new ApiResponse("event update");
        }
        return new ApiResponse("invalid ");
    }
    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteEvent(@PathVariable int index){
        if (index>=0&&index<events.size()){
            events.remove(index);
            return new ApiResponse("delete event");
        }
        return new ApiResponse("invalid");
    }
    @PutMapping("/change/{id}")
    public ApiResponse changeEvent(@PathVariable int id){
        for (Event eve:events){
            if (eve.getId()==id){
                eve.setId(id);
                return new ApiResponse("change event");
            }
        }
        return new ApiResponse("invalid");

    }
    @GetMapping("/search/{id}")
    public Event searchEvent(@PathVariable int id   ){
        for (Event eve :events){
            if (eve.getId()==id){
                return eve;
            }
        }
        return null;
    }


}
