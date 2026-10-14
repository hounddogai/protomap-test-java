package com.acme.finance.fpna.variance.profile;

public record VarianceSnapshotStartsAtOffsetAdjuster(double weight) implements VarianceSnapshotFactor {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(VarianceSnapshot item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
