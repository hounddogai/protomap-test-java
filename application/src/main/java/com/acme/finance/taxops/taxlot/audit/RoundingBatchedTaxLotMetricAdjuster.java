package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedTaxLotMetricAdjuster(double step) implements BatchedTaxLotMetricFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedTaxLotMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
