package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionAllocationFxRateRangeRule(double min, double max) implements PlanVersionAllocationRule {
    @Override
    public List<String> check(PlanVersionAllocation item) {
        double value = item.getFxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("fx rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("fx rate %s is above %s", value, max));
        }
        return problems;
    }
}
