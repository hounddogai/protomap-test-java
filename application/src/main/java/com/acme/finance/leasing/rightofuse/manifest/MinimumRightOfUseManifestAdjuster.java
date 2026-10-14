package com.acme.finance.leasing.rightofuse.manifest;

public record MinimumRightOfUseManifestAdjuster(double minimum) implements RightOfUseManifestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
