package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotAllocationAdjuster(double step) implements TaxLotAllocationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
