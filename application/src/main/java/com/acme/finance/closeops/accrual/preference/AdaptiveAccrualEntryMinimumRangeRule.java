package com.acme.finance.closeops.accrual.preference;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAccrualEntryMinimumRangeRule(double min, double max) implements AdaptiveAccrualEntryRule {
    @Override
    public List<String> check(AdaptiveAccrualEntry item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
