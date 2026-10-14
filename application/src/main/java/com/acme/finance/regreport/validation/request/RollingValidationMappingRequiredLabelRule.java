package com.acme.finance.regreport.validation.request;

import java.util.ArrayList;
import java.util.List;

public record RollingValidationMappingRequiredLabelRule(String message) implements RollingValidationMappingRule {
    @Override
    public List<String> check(RollingValidationMapping item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
