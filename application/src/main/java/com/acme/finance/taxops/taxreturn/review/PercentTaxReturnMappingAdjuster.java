package com.acme.finance.taxops.taxreturn.review;

public record PercentTaxReturnMappingAdjuster(double percent) implements TaxReturnMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
