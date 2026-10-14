package com.acme.finance.leasing.renewal.tier;

public record PercentRenewalCycleAdjuster(double percent) implements RenewalCycleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RenewalCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
