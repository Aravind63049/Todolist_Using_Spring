package com.WorkOfTheDay.WorkOfTheDay;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.HashMap;

@Service
public class WorkOfTheDayService {
    @Autowired
    public  WorkOftheDayRepository workOftheDayRepository;
    public String Add(WorkOfTheDay workOfTheDay){
        return workOftheDayRepository.Add(workOfTheDay);

    }
    public  String  Update(int id,WorkOfTheDay workOfTheDay){
        return workOftheDayRepository.Update(id,workOfTheDay);

    }
    public  String getById(int id){
        return workOftheDayRepository.getById(id);

    }
    public HashMap<Integer,String> getAll(){
        return workOftheDayRepository.getAll();
    }
    public String delete(@PathVariable int id){
        return workOftheDayRepository.delete(id);
    }
}
