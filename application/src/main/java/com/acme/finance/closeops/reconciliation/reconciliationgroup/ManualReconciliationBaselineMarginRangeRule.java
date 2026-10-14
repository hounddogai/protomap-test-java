package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record ManualReconciliationBaselineMarginRangeRule(
        double min,
        double max) implements ManualReconciliationBaselineRule {
    @Override
    public List<String> check(ManualReconciliationBaseline item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
