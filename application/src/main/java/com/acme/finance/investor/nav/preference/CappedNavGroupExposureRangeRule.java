package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public record CappedNavGroupExposureRangeRule(double min, double max) implements CappedNavGroupRule {
    @Override
    public List<String> check(CappedNavGroup item) {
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
