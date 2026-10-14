package com.acme.finance.investor.allocation.allocationadjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationGroupAdjuster(double step) implements AllocationGroupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
