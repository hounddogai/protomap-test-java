package com.acme.finance.credit.covenant.mapping;

import java.util.Map;

public record SegmentCovenantCheckpointAdjuster(Map<String, Double> factors) implements CovenantCheckpointModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(CovenantCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
