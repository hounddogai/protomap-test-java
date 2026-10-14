package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.ArrayList;
import java.util.List;

public record FallbackCapitalCallAssignmentFloorValueRangeRule(
        double min,
        double max) implements FallbackCapitalCallAssignmentRule {
    @Override
    public List<String> check(FallbackCapitalCallAssignment item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
