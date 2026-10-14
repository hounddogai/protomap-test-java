package com.acme.finance.leasing.renewal.window;

public record RenewalCheckpointCreatedAtOffsetAdjuster(double weight) implements RenewalCheckpointModifier {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(RenewalCheckpoint item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
