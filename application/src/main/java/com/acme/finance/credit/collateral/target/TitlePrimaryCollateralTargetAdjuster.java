package com.acme.finance.credit.collateral.target;

import java.util.Map;

public record TitlePrimaryCollateralTargetAdjuster(
        Map<String, Double> factors) implements PrimaryCollateralTargetAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PrimaryCollateralTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
