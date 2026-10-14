package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record PrimaryHeadcountPlanEstimateCostRangeRule(
        double min,
        double max) implements PrimaryHeadcountPlanEstimateRule {
    @Override
    public List<String> check(PrimaryHeadcountPlanEstimate item) {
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
