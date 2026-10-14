package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public record GlobalExposureMappingRequiredCodeRule(String message) implements GlobalExposureMappingRule {
    @Override
    public List<String> check(GlobalExposureMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
