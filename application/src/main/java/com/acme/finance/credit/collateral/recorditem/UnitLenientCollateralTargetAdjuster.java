package com.acme.finance.credit.collateral.recorditem;

import java.util.Map;

public record UnitLenientCollateralTargetAdjuster(Map<String, Double> factors) implements LenientCollateralTargetStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(LenientCollateralTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
