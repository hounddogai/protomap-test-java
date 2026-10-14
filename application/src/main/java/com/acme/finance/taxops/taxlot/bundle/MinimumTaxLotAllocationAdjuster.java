package com.acme.finance.taxops.taxlot.bundle;

public record MinimumTaxLotAllocationAdjuster(double minimum) implements TaxLotAllocationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
