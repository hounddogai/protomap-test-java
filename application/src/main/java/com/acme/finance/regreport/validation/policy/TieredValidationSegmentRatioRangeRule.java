package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.List;

public record TieredValidationSegmentRatioRangeRule(double min, double max) implements TieredValidationSegmentRule {
    @Override
    public List<String> check(TieredValidationSegment item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
