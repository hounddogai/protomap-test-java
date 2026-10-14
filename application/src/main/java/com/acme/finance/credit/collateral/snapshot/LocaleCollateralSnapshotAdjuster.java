package com.acme.finance.credit.collateral.snapshot;

import java.util.Map;

public record LocaleCollateralSnapshotAdjuster(Map<String, Double> factors) implements CollateralSnapshotStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(CollateralSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
