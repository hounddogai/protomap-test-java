package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public record PendingCashPositionBundleMaximumRangeRule(
        double min,
        double max) implements PendingCashPositionBundleRule {
    @Override
    public List<String> check(PendingCashPositionBundle item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
