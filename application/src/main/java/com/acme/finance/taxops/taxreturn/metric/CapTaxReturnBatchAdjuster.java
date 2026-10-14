package com.acme.finance.taxops.taxreturn.metric;

public record CapTaxReturnBatchAdjuster(double cap) implements TaxReturnBatchStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxReturnBatch item, double value) {
        return Math.min(value, cap);
    }
}
