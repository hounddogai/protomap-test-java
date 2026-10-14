package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.List;

public record ValidationPlanCodeLengthRule(int maxLength) implements ValidationPlanRule {
    @Override
    public List<String> check(ValidationPlan item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
