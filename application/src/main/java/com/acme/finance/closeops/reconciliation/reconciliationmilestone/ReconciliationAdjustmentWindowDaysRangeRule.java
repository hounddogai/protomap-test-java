package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationAdjustmentWindowDaysRangeRule(int min, int max) implements ReconciliationAdjustmentRule {
    @Override
    public List<String> check(ReconciliationAdjustment item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
