package com.acme.finance.closeops.reconciliation.budget;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationSummaryGraceDaysRangeRule(int min, int max) implements ReconciliationSummaryRule {
    @Override
    public List<String> check(ReconciliationSummary item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
