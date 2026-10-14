package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationDraftExposureRangeRule(
        double min,
        double max) implements FallbackReconciliationDraftRule {
    @Override
    public List<String> check(FallbackReconciliationDraft item) {
        double value = item.getExposure();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("exposure %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("exposure %s is above %s", value, max));
        }
        return problems;
    }
}
