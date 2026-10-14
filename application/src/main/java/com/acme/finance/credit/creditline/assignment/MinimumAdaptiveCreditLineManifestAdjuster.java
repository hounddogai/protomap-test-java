package com.acme.finance.credit.creditline.assignment;

public record MinimumAdaptiveCreditLineManifestAdjuster(double minimum) implements AdaptiveCreditLineManifestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveCreditLineManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
