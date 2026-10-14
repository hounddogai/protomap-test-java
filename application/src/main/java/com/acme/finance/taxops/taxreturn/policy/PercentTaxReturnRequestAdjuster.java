package com.acme.finance.taxops.taxreturn.policy;

public record PercentTaxReturnRequestAdjuster(double percent) implements TaxReturnRequestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
