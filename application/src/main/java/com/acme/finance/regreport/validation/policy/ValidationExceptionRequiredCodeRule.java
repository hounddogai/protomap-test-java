package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.List;

public record ValidationExceptionRequiredCodeRule(String message) implements ValidationExceptionRule {
    @Override
    public List<String> check(ValidationException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
