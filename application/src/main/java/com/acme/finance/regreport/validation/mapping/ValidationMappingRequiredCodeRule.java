package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.List;

public record ValidationMappingRequiredCodeRule(String message) implements ValidationMappingRule {
    @Override
    public List<String> check(ValidationMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
