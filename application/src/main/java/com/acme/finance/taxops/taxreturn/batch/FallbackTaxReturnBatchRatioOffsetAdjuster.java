package com.acme.finance.taxops.taxreturn.batch;

public record FallbackTaxReturnBatchRatioOffsetAdjuster(double weight) implements FallbackTaxReturnBatchFactor {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(FallbackTaxReturnBatch item, double value) {
        return value + item.getRatio() * weight;
    }
}
