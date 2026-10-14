package com.acme.finance.credit.collateral.cycle;

import java.util.Map;

public record LabelSeasonalCollateralCycleAdjuster(Map<String, Double> factors) implements SeasonalCollateralCycleStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SeasonalCollateralCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
