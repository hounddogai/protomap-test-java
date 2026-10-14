package com.acme.finance.closeops.consolidation.reservation;

import java.util.Map;

public record LabelWeightedConsolidationEstimateAdjuster(
        Map<String, Double> factors) implements WeightedConsolidationEstimateModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(WeightedConsolidationEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
