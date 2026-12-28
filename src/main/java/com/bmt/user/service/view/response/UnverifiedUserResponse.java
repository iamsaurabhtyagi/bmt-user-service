package com.bmt.user.service.view.response;

import com.common.model.user.UserType;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UnverifiedUserResponse {
    private String username;
    private String email;
    private String phone;
    private UserType userType;
}
