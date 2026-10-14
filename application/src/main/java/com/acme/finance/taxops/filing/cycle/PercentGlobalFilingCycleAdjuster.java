package com.acme.finance.taxops.filing.cycle;

public record PercentGlobalFilingCycleAdjuster(double percent) implements GlobalFilingCycleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalFilingCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
