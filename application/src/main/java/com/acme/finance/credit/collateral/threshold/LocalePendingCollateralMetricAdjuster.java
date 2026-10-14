package com.acme.finance.credit.collateral.threshold;

import java.util.Map;

public record LocalePendingCollateralMetricAdjuster(
        Map<String, Double> factors) implements PendingCollateralMetricStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(PendingCollateralMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
