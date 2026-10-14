package com.acme.finance.closeops.reconciliation.cycle;

import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationSummaryExposureRangeRule(
        double min,
        double max) implements LenientReconciliationSummaryRule {
    @Override
    public List<String> check(LenientReconciliationSummary item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
