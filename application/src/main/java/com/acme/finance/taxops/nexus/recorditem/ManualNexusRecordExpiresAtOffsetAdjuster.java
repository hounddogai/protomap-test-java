package com.acme.finance.taxops.nexus.recorditem;

public record ManualNexusRecordExpiresAtOffsetAdjuster(double weight) implements ManualNexusRecordStep {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(ManualNexusRecord item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
