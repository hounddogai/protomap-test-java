package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public record StrictPeriodCloseSummaryRequiredTitleRule(String message) implements StrictPeriodCloseSummaryRule {
    @Override
    public List<String> check(StrictPeriodCloseSummary item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
