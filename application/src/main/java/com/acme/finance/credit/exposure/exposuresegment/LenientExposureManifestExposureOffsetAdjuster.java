package com.acme.finance.credit.exposure.exposuresegment;

public record LenientExposureManifestExposureOffsetAdjuster(double weight) implements LenientExposureManifestStep {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(LenientExposureManifest item, double value) {
        return value + item.getExposure() * weight;
    }
}
