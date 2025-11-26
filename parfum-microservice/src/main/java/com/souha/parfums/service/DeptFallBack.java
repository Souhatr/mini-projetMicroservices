package com.souha.parfums.service;

import com.souha.parfums.dto.MarqueDto;
import org.springframework.stereotype.Component;

@Component
public class DeptFallBack implements APIClient{
    @Override
    public MarqueDto getMarqByCode(String marqueCode) {
        return null;
    }
}
