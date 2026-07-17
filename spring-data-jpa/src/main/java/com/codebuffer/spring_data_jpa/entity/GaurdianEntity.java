package com.codebuffer.spring_data_jpa.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GaurdianEntity {
  
	private String name;
	private String email;
	private String mobile;
}
