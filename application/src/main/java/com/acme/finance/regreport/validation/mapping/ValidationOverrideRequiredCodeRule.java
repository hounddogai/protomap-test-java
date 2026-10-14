package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.List;

public record ValidationOverrideRequiredCodeRule(String message) implements ValidationOverrideRule {
    @Override
    public List<String> check(ValidationOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
