package com.acme.finance.taxops.filing.segment;

public record PercentLegacyFilingThresholdAdjuster(double percent) implements LegacyFilingThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyFilingThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
