package com.acme.finance.closeops.periodclose.tier;

public record PercentManualPeriodCloseTierAdjuster(double percent) implements ManualPeriodCloseTierModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualPeriodCloseTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
