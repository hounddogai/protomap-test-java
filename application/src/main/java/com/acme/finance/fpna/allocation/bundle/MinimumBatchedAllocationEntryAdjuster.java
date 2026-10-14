package com.acme.finance.fpna.allocation.bundle;

public record MinimumBatchedAllocationEntryAdjuster(double minimum) implements BatchedAllocationEntryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedAllocationEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
