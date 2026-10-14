package com.acme.finance.fpna.variance.group;

import java.util.ArrayList;
import java.util.List;

public record VarianceGroupRatioRangeRule(double min, double max) implements VarianceGroupRule {
    @Override
    public List<String> check(VarianceGroup item) {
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
