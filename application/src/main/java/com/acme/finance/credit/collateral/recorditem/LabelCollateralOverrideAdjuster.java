package com.acme.finance.credit.collateral.recorditem;

import java.util.Map;

public record LabelCollateralOverrideAdjuster(Map<String, Double> factors) implements CollateralOverrideFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CollateralOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
