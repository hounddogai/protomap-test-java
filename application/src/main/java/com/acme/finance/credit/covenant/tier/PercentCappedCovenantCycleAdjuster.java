package com.acme.finance.credit.covenant.tier;

public record PercentCappedCovenantCycleAdjuster(double percent) implements CappedCovenantCycleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedCovenantCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
