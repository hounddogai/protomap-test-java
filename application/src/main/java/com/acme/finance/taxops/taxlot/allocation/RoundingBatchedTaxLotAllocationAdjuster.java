package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedTaxLotAllocationAdjuster(double step) implements BatchedTaxLotAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedTaxLotAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
