package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.List;

public record SeasonalSweepThresholdVersionRangeRule(int min, int max) implements SeasonalSweepThresholdRule {
    @Override
    public List<String> check(SeasonalSweepThreshold item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
