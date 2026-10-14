package com.acme.finance.cashmgmt.sweep.slot;

import java.util.ArrayList;
import java.util.List;

public record SweepVariancePrincipalRangeRule(double min, double max) implements SweepVarianceRule {
    @Override
    public List<String> check(SweepVariance item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
