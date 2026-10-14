package com.acme.finance.spendctl.policybreach.ledger;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachMetricRequiredTitleRule(String message) implements PolicyBreachMetricRule {
    @Override
    public List<String> check(PolicyBreachMetric item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
