package com.acme.finance.investor.capitalcall.estimate;

public record CapCapitalCallCycleAdjuster(double cap) implements CapitalCallCycleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CapitalCallCycle item, double value) {
        return Math.min(value, cap);
    }
}
