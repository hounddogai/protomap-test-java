package com.acme.finance.credit.collateral.manifest;

import java.util.Map;

public record LabelCollateralVarianceAdjuster(Map<String, Double> factors) implements CollateralVarianceModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CollateralVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
