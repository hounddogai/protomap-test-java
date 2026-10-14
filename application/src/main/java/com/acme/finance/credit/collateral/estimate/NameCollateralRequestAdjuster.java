package com.acme.finance.credit.collateral.estimate;

import java.util.Map;

public record NameCollateralRequestAdjuster(Map<String, Double> factors) implements CollateralRequestFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CollateralRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
