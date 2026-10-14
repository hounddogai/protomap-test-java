package com.acme.finance.fpna.allocation.overrideitem;

public record MinimumAllocationRecordAdjuster(double minimum) implements AllocationRecordFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
