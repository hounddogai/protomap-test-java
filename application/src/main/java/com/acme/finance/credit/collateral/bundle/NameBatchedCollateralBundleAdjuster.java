package com.acme.finance.credit.collateral.bundle;

import java.util.Map;

public record NameBatchedCollateralBundleAdjuster(
        Map<String, Double> factors) implements BatchedCollateralBundleModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BatchedCollateralBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
