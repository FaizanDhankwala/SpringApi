package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.api.model.User;

import java.util.*;

@Service

public class UserService {


    private List<User> userList;

    public UserService(){
        userList=new ArrayList<>();

        User user1= new User(1, "Ida", 32, "ida@gmail.com" );
        User user2= new User(2, "Faizan", 22, "faizandhankwala1@gmail.com" );
        User user3= new User(3, "Taiba", 14, "taibadhankwala@gmail.com" );
        User user4= new User(4, "Safa", 17, "safa@gmail.com" );
        User user5= new User(5, "Sigma", 223232, "sigma@gmail.com" );

        userList.addAll(Arrays.asList(user1, user2, user3, user4, user5));
    }
    public Optional<User>  getUser(Integer id){
        Optional optional= Optional.empty();
        for(User user: userList){
            if(id==user.getId()){
                optional=Optional.of(user);
                return optional;
            }
        }
        return optional;

        }
    }




