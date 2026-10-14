package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitEntryExposureRangeRule(double min, double max) implements SpendLimitEntryRule {
    @Override
    public List<String> check(SpendLimitEntry item) {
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
