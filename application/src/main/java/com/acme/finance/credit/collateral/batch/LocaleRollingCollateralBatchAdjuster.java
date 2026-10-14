package com.acme.finance.credit.collateral.batch;

import java.util.Map;

public record LocaleRollingCollateralBatchAdjuster(
        Map<String, Double> factors) implements RollingCollateralBatchAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(RollingCollateralBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
