package com.acme.finance.taxops.nexus.adjustment;

public record DefaultNexusAdjustmentUpdatedAtOffsetAdjuster(double weight) implements DefaultNexusAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(DefaultNexusAdjustment item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
