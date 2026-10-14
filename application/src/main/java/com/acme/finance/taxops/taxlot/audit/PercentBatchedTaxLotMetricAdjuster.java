package com.acme.finance.taxops.taxlot.audit;

public record PercentBatchedTaxLotMetricAdjuster(double percent) implements BatchedTaxLotMetricFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedTaxLotMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
