package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationMilestoneAdjuster(double step) implements AllocationMilestoneStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
