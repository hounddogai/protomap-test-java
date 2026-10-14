package com.acme.finance.closeops.consolidation.rule;

public record FallbackConsolidationTargetDurationMinutesOffsetAdjuster(
        double weight) implements FallbackConsolidationTargetFactor {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(FallbackConsolidationTarget item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
