package com.acme.finance.investor.capitalcall.cycle;

public record PercentLegacyCapitalCallCycleAdjuster(double percent) implements LegacyCapitalCallCycleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyCapitalCallCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
