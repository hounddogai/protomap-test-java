package com.acme.finance.credit.collateral.collateralcycle;

import java.util.Map;

public record LabelRegionalCollateralCycleAdjuster(
        Map<String, Double> factors) implements RegionalCollateralCycleFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RegionalCollateralCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
