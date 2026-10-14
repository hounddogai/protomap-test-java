package com.acme.finance.credit.collateral.collateralbundle;

import java.util.Map;

public record SourceLegacyCollateralRequestAdjuster(
        Map<String, Double> factors) implements LegacyCollateralRequestAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(LegacyCollateralRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
