package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPeriodCloseRecordExposureRangeRule(
        double min,
        double max) implements SeasonalPeriodCloseRecordRule {
    @Override
    public List<String> check(SeasonalPeriodCloseRecord item) {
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
