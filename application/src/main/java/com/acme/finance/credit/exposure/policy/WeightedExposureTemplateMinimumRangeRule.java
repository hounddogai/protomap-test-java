package com.acme.finance.credit.exposure.policy;

import java.util.ArrayList;
import java.util.List;

public record WeightedExposureTemplateMinimumRangeRule(double min, double max) implements WeightedExposureTemplateRule {
    @Override
    public List<String> check(WeightedExposureTemplate item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
