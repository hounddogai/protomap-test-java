package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;

public record RollingValidationSegmentMaximumRangeRule(double min, double max) implements RollingValidationSegmentRule {
    @Override
    public List<String> check(RollingValidationSegment item) {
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
