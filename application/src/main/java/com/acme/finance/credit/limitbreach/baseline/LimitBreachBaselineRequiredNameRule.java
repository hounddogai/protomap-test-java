package com.acme.finance.credit.limitbreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachBaselineRequiredNameRule(String message) implements LimitBreachBaselineRule {
    @Override
    public List<String> check(LimitBreachBaseline item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
