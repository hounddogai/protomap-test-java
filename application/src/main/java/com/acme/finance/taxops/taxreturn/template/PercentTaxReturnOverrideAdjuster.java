package com.acme.finance.taxops.taxreturn.template;

public record PercentTaxReturnOverrideAdjuster(double percent) implements TaxReturnOverrideStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
