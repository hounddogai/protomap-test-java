package com.acme.finance.investor.nav.checkpoint;

public record PercentNavThresholdAdjuster(double percent) implements NavThresholdStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NavThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
