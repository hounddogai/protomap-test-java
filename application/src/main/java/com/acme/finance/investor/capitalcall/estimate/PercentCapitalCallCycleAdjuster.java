package com.acme.finance.investor.capitalcall.estimate;

public record PercentCapitalCallCycleAdjuster(double percent) implements CapitalCallCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
