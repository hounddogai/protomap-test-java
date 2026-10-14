package com.acme.finance.taxops.taxlot.bundle;

public record PercentTaxLotAllocationAdjuster(double percent) implements TaxLotAllocationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxLotAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
