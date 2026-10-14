package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.List;

public record GlobalReconciliationCycleGraceDaysRangeRule(int min, int max) implements GlobalReconciliationCycleRule {
    @Override
    public List<String> check(GlobalReconciliationCycle item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
