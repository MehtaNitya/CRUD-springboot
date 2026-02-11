package com.example.java.repository;

import com.example.java.entity.UserInfo;
import org.springframework.data.repository.Repository;

interface UserInfoRepository extends Repository<UserInfo, Long> {
}
