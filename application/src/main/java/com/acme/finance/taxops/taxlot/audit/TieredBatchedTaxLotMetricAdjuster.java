package com.acme.finance.taxops.taxlot.audit;

import java.util.List;

public record TieredBatchedTaxLotMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedTaxLotMetricFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedTaxLotMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
