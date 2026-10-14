package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public record PrimaryFilingExceptionThresholdRangeRule(double min, double max) implements PrimaryFilingExceptionRule {
    @Override
    public List<String> check(PrimaryFilingException item) {
        double value = item.getThreshold();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("threshold %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("threshold %s is above %s", value, max));
        }
        return problems;
    }
}
