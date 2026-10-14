package com.acme.finance.closeops.consolidation.snapshot;

public record AdaptiveConsolidationTargetFloorValueOffsetAdjuster(
        double weight) implements AdaptiveConsolidationTargetFactor {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(AdaptiveConsolidationTarget item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
