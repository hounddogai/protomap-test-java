package com.acme.finance.investor.allocation.claim;

public record MinimumAllocationClaimAdjuster(double minimum) implements AllocationClaimFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
