package com.acme.finance.closeops.periodclose.estimate;

public record CapPeriodCloseBundleAdjuster(double cap) implements PeriodCloseBundleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseBundle item, double value) {
        return Math.min(value, cap);
    }
}
