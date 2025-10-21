package com.WorkOfTheDay.WorkOfTheDay;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/Todo")
public class WorkOfTheDayController {
    @Autowired
    public  WorkOfTheDayService workOfTheDayService;

    @PostMapping("/add")
    public String Add(@RequestBody WorkOfTheDay workOfTheDay){
        return workOfTheDayService.Add(workOfTheDay);
    }
    @PutMapping("/update/{id}")
    public  String  Update(@PathVariable int id,@RequestBody  WorkOfTheDay workOfTheDay){
        return workOfTheDayService.Update(id,workOfTheDay);
    }
    @GetMapping("/{id}")
    public  String getById(@PathVariable int id){
        return workOfTheDayService.getById(id);

    }
    @GetMapping("/all")
    public HashMap<Integer,String> getAll(){
        return workOfTheDayService.getAll();
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        return workOfTheDayService.delete(id);
    }
}
