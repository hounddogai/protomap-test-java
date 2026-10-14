package com.acme.finance.cashmgmt.cashposition.segment;

public record CapScheduledCashPositionBundleAdjuster(double cap) implements ScheduledCashPositionBundleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledCashPositionBundle item, double value) {
        return Math.min(value, cap);
    }
}
