package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachProfileRequiredTitleRule(String message) implements PolicyBreachProfileRule {
    @Override
    public List<String> check(PolicyBreachProfile item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
