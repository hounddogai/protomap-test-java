package com.acme.finance.credit.collateral.claim;

import java.util.Map;

public record CategoryStrictCollateralTargetAdjuster(
        Map<String, Double> factors) implements StrictCollateralTargetModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(StrictCollateralTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
