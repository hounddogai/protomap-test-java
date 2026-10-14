package com.acme.finance.credit.collateral.batch;

import java.util.Map;

public record TitleManualCollateralSegmentAdjuster(
        Map<String, Double> factors) implements ManualCollateralSegmentModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ManualCollateralSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
