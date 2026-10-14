package com.acme.finance.credit.covenant.cycle;

public record PercentCovenantThresholdAdjuster(double percent) implements CovenantThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
