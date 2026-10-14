package com.acme.finance.taxops.withholding.bundle;

public record PercentWithholdingThresholdAdjuster(double percent) implements WithholdingThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WithholdingThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
