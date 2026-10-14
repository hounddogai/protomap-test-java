package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationClaimAdjuster(double step) implements AllocationClaimFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
