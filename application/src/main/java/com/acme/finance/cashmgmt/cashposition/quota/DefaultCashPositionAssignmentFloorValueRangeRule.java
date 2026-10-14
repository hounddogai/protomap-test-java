package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public record DefaultCashPositionAssignmentFloorValueRangeRule(
        double min,
        double max) implements DefaultCashPositionAssignmentRule {
    @Override
    public List<String> check(DefaultCashPositionAssignment item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
