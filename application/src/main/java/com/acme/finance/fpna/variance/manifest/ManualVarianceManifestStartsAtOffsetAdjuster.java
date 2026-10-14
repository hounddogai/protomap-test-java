package com.acme.finance.fpna.variance.manifest;

public record ManualVarianceManifestStartsAtOffsetAdjuster(double weight) implements ManualVarianceManifestStep {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(ManualVarianceManifest item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
