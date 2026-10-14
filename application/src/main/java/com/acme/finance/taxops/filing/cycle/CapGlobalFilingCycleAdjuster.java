package com.acme.finance.taxops.filing.cycle;

public record CapGlobalFilingCycleAdjuster(double cap) implements GlobalFilingCycleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalFilingCycle item, double value) {
        return Math.min(value, cap);
    }
}
