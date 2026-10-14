package com.acme.finance.taxops.taxlot.allocation;

public record CapBatchedTaxLotAllocationAdjuster(double cap) implements BatchedTaxLotAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedTaxLotAllocation item, double value) {
        return Math.min(value, cap);
    }
}
