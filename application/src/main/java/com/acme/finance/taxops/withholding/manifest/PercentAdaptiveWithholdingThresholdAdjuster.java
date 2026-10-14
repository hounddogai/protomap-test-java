package com.acme.finance.taxops.withholding.manifest;

public record PercentAdaptiveWithholdingThresholdAdjuster(
        double percent) implements AdaptiveWithholdingThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveWithholdingThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
