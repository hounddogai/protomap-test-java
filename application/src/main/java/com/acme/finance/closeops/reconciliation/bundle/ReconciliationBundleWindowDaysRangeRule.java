package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationBundleWindowDaysRangeRule(int min, int max) implements ReconciliationBundleRule {
    @Override
    public List<String> check(ReconciliationBundle item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
