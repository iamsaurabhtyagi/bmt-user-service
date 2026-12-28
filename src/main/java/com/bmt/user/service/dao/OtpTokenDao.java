package com.bmt.user.service.dao;

import com.common.model.user.OtpToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OtpTokenDao extends JpaRepository<OtpToken, UUID> {
}
