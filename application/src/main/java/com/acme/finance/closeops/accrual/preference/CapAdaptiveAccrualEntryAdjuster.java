package com.acme.finance.closeops.accrual.preference;

public record CapAdaptiveAccrualEntryAdjuster(double cap) implements AdaptiveAccrualEntryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveAccrualEntry item, double value) {
        return Math.min(value, cap);
    }
}
