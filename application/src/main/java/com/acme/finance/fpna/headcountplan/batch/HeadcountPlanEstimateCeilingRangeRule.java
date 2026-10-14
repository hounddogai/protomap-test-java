package com.acme.finance.fpna.headcountplan.batch;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanEstimateCeilingRangeRule(double min, double max) implements HeadcountPlanEstimateRule {
    @Override
    public List<String> check(HeadcountPlanEstimate item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
