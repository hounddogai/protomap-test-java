package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachExceptionRequiredCodeRule(String message) implements LimitBreachExceptionRule {
    @Override
    public List<String> check(LimitBreachException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
