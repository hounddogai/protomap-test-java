package com.acme.finance.taxops.taxlot.audit;

import java.util.Map;

public record CountryBatchedTaxLotMetricAdjuster(Map<String, Double> factors) implements BatchedTaxLotMetricFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(BatchedTaxLotMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
