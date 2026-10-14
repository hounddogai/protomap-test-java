package com.acme.finance.leasing.lease.slot;

public record PercentLeaseTierAdjuster(double percent) implements LeaseTierModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
