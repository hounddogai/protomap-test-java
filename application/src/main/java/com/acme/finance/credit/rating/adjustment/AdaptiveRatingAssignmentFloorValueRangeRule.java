package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingAssignmentFloorValueRangeRule(
        double min,
        double max) implements AdaptiveRatingAssignmentRule {
    @Override
    public List<String> check(AdaptiveRatingAssignment item) {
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
