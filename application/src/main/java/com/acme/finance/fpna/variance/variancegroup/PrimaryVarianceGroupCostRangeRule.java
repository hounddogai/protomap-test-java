package com.acme.finance.fpna.variance.variancegroup;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVarianceGroupCostRangeRule(double min, double max) implements PrimaryVarianceGroupRule {
    @Override
    public List<String> check(PrimaryVarianceGroup item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
