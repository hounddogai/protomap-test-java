package com.acme.finance.closeops.elimination.eliminationdraft;

import java.util.Map;

public record RegionStrictEliminationSegmentAdjuster(
        Map<String, Double> factors) implements StrictEliminationSegmentModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(StrictEliminationSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
