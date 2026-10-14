package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachExceptionRequiredLabelRule(String message) implements PolicyBreachExceptionRule {
    @Override
    public List<String> check(PolicyBreachException item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
