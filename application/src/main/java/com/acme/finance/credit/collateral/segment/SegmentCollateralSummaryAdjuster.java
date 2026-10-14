package com.acme.finance.credit.collateral.segment;

import java.util.Map;

public record SegmentCollateralSummaryAdjuster(Map<String, Double> factors) implements CollateralSummaryStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(CollateralSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
