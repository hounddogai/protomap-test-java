package com.acme.finance.credit.collateral.estimate;

import java.util.Map;

public record LabelTieredCollateralTargetAdjuster(Map<String, Double> factors) implements TieredCollateralTargetFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(TieredCollateralTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
