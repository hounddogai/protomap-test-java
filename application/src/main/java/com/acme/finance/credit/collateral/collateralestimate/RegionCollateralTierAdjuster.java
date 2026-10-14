package com.acme.finance.credit.collateral.collateralestimate;

import java.util.Map;

public record RegionCollateralTierAdjuster(Map<String, Double> factors) implements CollateralTierAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(CollateralTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
