package com.acme.finance.taxops.taxreturn.metric;

public record PercentTaxReturnBatchAdjuster(double percent) implements TaxReturnBatchStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
