package com.acme.finance.taxops.taxreturn.batch;

public record CapFallbackTaxReturnBatchAdjuster(double cap) implements FallbackTaxReturnBatchFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackTaxReturnBatch item, double value) {
        return Math.min(value, cap);
    }
}
