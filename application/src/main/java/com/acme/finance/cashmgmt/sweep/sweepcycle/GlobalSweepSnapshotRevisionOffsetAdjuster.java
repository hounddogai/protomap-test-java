package com.acme.finance.cashmgmt.sweep.sweepcycle;

public record GlobalSweepSnapshotRevisionOffsetAdjuster(double weight) implements GlobalSweepSnapshotFactor {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(GlobalSweepSnapshot item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
