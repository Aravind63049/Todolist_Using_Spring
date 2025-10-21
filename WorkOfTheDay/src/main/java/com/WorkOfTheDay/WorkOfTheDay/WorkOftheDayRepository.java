package com.WorkOfTheDay.WorkOfTheDay;

import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import javax.swing.plaf.PanelUI;
import java.util.HashMap;

@Repository
public class WorkOftheDayRepository {
    private HashMap<Integer,String > map = new HashMap<>();

    public String Add(WorkOfTheDay workOfTheDay){
        if(map.containsKey(workOfTheDay.getDay())){
            return "Already Exist";
        }else{
            map.put(workOfTheDay.getDay(), workOfTheDay.getWork());
        }
        return "Task is Added";
    }
    public  String  Update(int id,WorkOfTheDay workOfTheDay){
        if(map.containsKey(id)){
            map.put(id, workOfTheDay.getWork());
            return "Updated Task";
        }
        return "Doesn't Exist Task";
    }
    public  String getById(int id){
        if(map.containsKey(id)){
            return map.get(id).toString();
        }
        return "Doesn't exist";
    }
    public  HashMap<Integer,String> getAll(){
        return map;
    }
    public String delete(@PathVariable int id){
        if(map.containsKey(id)){
            map.remove(id);
        }else{
            return "Task Doesn't Exists";
        }
        return "Task deleted";
    }
}
