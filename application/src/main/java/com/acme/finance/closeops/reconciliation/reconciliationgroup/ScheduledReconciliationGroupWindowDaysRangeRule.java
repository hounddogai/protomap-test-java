package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReconciliationGroupWindowDaysRangeRule(
        int min,
        int max) implements ScheduledReconciliationGroupRule {
    @Override
    public List<String> check(ScheduledReconciliationGroup item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
