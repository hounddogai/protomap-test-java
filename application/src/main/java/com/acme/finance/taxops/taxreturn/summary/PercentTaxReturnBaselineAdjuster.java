package com.acme.finance.taxops.taxreturn.summary;

public record PercentTaxReturnBaselineAdjuster(double percent) implements TaxReturnBaselineStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
