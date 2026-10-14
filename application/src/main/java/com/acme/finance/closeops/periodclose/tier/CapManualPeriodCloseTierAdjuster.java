package com.acme.finance.closeops.periodclose.tier;

public record CapManualPeriodCloseTierAdjuster(double cap) implements ManualPeriodCloseTierModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualPeriodCloseTier item, double value) {
        return Math.min(value, cap);
    }
}
