package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationAdjustmentSequenceRangeRule(int min, int max) implements CappedAllocationAdjustmentRule {
    @Override
    public List<String> check(CappedAllocationAdjustment item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
