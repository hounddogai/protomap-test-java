package com.acme.finance.fpna.allocation.request;

public record MinimumAllocationRequestAdjuster(double minimum) implements AllocationRequestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
