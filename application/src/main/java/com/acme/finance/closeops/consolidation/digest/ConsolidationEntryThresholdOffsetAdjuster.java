package com.acme.finance.closeops.consolidation.digest;

public record ConsolidationEntryThresholdOffsetAdjuster(double weight) implements ConsolidationEntryFactor {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(ConsolidationEntry item, double value) {
        return value + item.getThreshold() * weight;
    }
}
