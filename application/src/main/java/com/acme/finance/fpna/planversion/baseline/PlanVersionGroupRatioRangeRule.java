package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionGroupRatioRangeRule(double min, double max) implements PlanVersionGroupRule {
    @Override
    public List<String> check(PlanVersionGroup item) {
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
