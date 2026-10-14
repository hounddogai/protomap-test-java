package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAllocationClaimMaximumRangeRule(double min, double max) implements ScheduledAllocationClaimRule {
    @Override
    public List<String> check(ScheduledAllocationClaim item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
