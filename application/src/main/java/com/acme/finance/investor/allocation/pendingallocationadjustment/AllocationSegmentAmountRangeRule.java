package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;
import java.util.List;

public record AllocationSegmentAmountRangeRule(double min, double max) implements AllocationSegmentRule {
    @Override
    public List<String> check(AllocationSegment item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
