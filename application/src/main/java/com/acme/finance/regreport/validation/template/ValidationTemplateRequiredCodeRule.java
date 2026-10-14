package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.List;

public record ValidationTemplateRequiredCodeRule(String message) implements ValidationTemplateRule {
    @Override
    public List<String> check(ValidationTemplate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
