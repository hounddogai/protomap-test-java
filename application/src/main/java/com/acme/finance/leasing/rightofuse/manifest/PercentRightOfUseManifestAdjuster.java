package com.acme.finance.leasing.rightofuse.manifest;

public record PercentRightOfUseManifestAdjuster(double percent) implements RightOfUseManifestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RightOfUseManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
