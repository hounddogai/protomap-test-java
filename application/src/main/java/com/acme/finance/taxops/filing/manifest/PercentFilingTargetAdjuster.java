package com.acme.finance.taxops.filing.manifest;

public record PercentFilingTargetAdjuster(double percent) implements FilingTargetStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
