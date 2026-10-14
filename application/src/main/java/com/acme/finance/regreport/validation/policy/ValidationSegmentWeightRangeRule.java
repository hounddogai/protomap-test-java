package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.List;

public record ValidationSegmentWeightRangeRule(double min, double max) implements ValidationSegmentRule {
    @Override
    public List<String> check(ValidationSegment item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
