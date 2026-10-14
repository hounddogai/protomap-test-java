package com.acme.finance.taxops.taxreturn.metric;

public record PercentTaxReturnRecordAdjuster(double percent) implements TaxReturnRecordFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
