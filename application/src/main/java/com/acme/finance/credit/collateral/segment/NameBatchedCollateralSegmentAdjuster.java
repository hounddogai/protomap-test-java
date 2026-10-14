package com.acme.finance.credit.collateral.segment;

import java.util.Map;

public record NameBatchedCollateralSegmentAdjuster(
        Map<String, Double> factors) implements BatchedCollateralSegmentStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BatchedCollateralSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
