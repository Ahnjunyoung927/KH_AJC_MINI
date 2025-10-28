package com.kh.spring.youtuber.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.kh.spring.youtuber.model.service.YoutuberService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("youtubers") // 이 컨트롤러에서 공통적으로 사용할 매핑값을 위로 뺐음
@RequiredArgsConstructor
public class YoutuberController {
	
	private final YoutuberService youtuberService;
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
