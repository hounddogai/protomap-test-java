package com.acme.finance.regreport.statutoryreturn.entry;

public record PercentRollingStatutoryReturnThresholdAdjuster(
        double percent) implements RollingStatutoryReturnThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingStatutoryReturnThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
