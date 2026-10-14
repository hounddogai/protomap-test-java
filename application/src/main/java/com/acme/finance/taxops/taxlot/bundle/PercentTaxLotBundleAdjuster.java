package com.acme.finance.taxops.taxlot.bundle;

public record PercentTaxLotBundleAdjuster(double percent) implements TaxLotBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxLotBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
