package com.acme.finance.cashmgmt.sweep.cycle;

public record SweepSnapshotPrincipalOffsetAdjuster(double weight) implements SweepSnapshotFactor {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(SweepSnapshot item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
