package com.acme.finance.taxops.filing.filingadjustment;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingAdjustmentExposureRangeRule(double min, double max) implements GlobalFilingAdjustmentRule {
    @Override
    public List<String> check(GlobalFilingAdjustment item) {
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
