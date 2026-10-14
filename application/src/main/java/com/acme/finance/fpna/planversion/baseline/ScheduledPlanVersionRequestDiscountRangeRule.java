package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPlanVersionRequestDiscountRangeRule(
        double min,
        double max) implements ScheduledPlanVersionRequestRule {
    @Override
    public List<String> check(ScheduledPlanVersionRequest item) {
        double value = item.getDiscount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("discount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("discount %s is above %s", value, max));
        }
        return problems;
    }
}
