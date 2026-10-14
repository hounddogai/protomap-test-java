package com.acme.finance.taxops.withholding.slot;

public record PercentRollingWithholdingThresholdAdjuster(
        double percent) implements RollingWithholdingThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingWithholdingThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
