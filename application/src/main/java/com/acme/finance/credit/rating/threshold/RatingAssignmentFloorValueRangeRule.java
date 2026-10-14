package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.List;

public record RatingAssignmentFloorValueRangeRule(double min, double max) implements RatingAssignmentRule {
    @Override
    public List<String> check(RatingAssignment item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
