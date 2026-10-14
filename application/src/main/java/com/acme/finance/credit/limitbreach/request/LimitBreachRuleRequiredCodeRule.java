package com.acme.finance.credit.limitbreach.request;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachRuleRequiredCodeRule(String message) implements LimitBreachRuleRule {
    @Override
    public List<String> check(LimitBreachRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
