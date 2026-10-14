package com.acme.finance.taxops.filing.segment;

public record PercentDefaultFilingThresholdAdjuster(double percent) implements DefaultFilingThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultFilingThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
