package com.acme.finance.credit.exposure.manifest;

public record ExposureManifestBatchSizeOffsetAdjuster(double weight) implements ExposureManifestAdjuster {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(ExposureManifest item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
