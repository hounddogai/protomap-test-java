package com.acme.finance.spendctl.policybreach.audit;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachRuleRequiredNameRule(String message) implements PolicyBreachRuleRule {
    @Override
    public List<String> check(PolicyBreachRule item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
