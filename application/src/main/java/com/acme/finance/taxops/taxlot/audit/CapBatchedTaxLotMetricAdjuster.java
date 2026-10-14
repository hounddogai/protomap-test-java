package com.acme.finance.taxops.taxlot.audit;

public record CapBatchedTaxLotMetricAdjuster(double cap) implements BatchedTaxLotMetricFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedTaxLotMetric item, double value) {
        return Math.min(value, cap);
    }
}
