package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.List;

public record ScheduledValidationMappingRequiredCodeRule(String message) implements ScheduledValidationMappingRule {
    @Override
    public List<String> check(ScheduledValidationMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
