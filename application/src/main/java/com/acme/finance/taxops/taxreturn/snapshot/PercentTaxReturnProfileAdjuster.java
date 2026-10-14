package com.acme.finance.taxops.taxreturn.snapshot;

public record PercentTaxReturnProfileAdjuster(double percent) implements TaxReturnProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
