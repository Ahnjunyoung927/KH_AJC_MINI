package com.kh.spring.member.model.dto;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

// lombok을 활용한 세팅, 유지보수 편의성이 크게 증대됨, pom.xml에 라이브러리로 추가해서 사용가능
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MemberDTO {
	
	private String email;
	private String userPwd;
	private String userNickname;
	private Date enrollDate;
	
}
