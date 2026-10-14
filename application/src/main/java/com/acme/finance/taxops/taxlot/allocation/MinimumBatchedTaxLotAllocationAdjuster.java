package com.acme.finance.taxops.taxlot.allocation;

public record MinimumBatchedTaxLotAllocationAdjuster(double minimum) implements BatchedTaxLotAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedTaxLotAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
