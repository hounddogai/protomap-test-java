package com.acme.finance.cashmgmt.sweep.review;

import java.util.ArrayList;
import java.util.List;

public record SweepReviewFloorValueRangeRule(double min, double max) implements SweepReviewRule {
    @Override
    public List<String> check(SweepReview item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
