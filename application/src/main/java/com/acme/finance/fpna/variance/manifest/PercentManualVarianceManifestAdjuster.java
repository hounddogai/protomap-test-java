package com.acme.finance.fpna.variance.manifest;

public record PercentManualVarianceManifestAdjuster(double percent) implements ManualVarianceManifestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualVarianceManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
