package com.kh.spring.youtuber.model.service;

import org.springframework.stereotype.Service;

import com.kh.spring.utill.Pagination;
import com.kh.spring.youtuber.model.mapper.YoutuberMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class YoutuberServiceImpl implements YoutuberService {
	
	private final YoutuberMapper youtuberMapper;
	private final Pagination pagination;
	
	

}
