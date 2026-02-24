package controller;

import model.TopicModel;

import java.sql.Timestamp;
import java.util.ArrayList;

public class TopicController {
    ArrayList<TopicModel> topics=new ArrayList<>();
    int idCounter=1;

    public String addTopic(String name){
        if (name==null||name.trim().isEmpty()){
            return "Please enter topic name";
        }
        Timestamp timestamp=new Timestamp(System.currentTimeMillis());
        TopicModel topic=new TopicModel(idCounter++, name,timestamp,timestamp);
        topics.add(topic);
        return "Topic add Successfully";

    }
}
