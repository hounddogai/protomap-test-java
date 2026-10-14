package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public record WeightedCashPositionSegmentFloorValueRangeRule(
        double min,
        double max) implements WeightedCashPositionSegmentRule {
    @Override
    public List<String> check(WeightedCashPositionSegment item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
