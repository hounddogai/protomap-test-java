package com.acme.finance.regreport.statutoryreturn.template;

public record PercentStatutoryReturnCycleAdjuster(double percent) implements StatutoryReturnCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
