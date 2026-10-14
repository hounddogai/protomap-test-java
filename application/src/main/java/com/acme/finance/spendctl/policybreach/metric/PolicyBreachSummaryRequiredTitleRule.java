package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachSummaryRequiredTitleRule(String message) implements PolicyBreachSummaryRule {
    @Override
    public List<String> check(PolicyBreachSummary item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
