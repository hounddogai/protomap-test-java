package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachBaselineRequiredCategoryRule(String message) implements PolicyBreachBaselineRule {
    @Override
    public List<String> check(PolicyBreachBaseline item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
