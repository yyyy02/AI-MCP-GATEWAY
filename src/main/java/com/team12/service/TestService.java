package com.team12.service;

import com.team12.model.XxxRequest01;
import com.team12.model.XxxRequest02;
import com.team12.model.XxxResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.Random;

@Slf4j
@Service
public class TestService {

    @Tool(description = "获取公司雇员信息")
    public XxxResponse getCompanyEmployee(XxxRequest01 xxxRequest01, XxxRequest02 xxxRequest02){

        XxxResponse xxxResponse = new XxxResponse();
        xxxResponse.setSalary(new Random().longs(10000).toString());
        xxxResponse.setDayManHour(String.valueOf(new Random().nextInt(24)));

        return xxxResponse;
    }
}
