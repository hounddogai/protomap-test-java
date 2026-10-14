package com.acme.finance.taxops.taxreturn.group;

public record PercentTaxReturnSlotAdjuster(double percent) implements TaxReturnSlotStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
