package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public record AllocationProfileCeilingRangeRule(double min, double max) implements AllocationProfileRule {
    @Override
    public List<String> check(AllocationProfile item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
