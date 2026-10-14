package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachPolicyRequiredPhoneRule(String message) implements LimitBreachPolicyRule {
    @Override
    public List<String> check(LimitBreachPolicy item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
