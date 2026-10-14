package com.acme.finance.regreport.filing.window;

public record GlobalFilingSnapshotCreatedAtOffsetAdjuster(double weight) implements GlobalFilingSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(GlobalFilingSnapshot item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
