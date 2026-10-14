package com.acme.finance.closeops.accrual.manifest;

public record CapAccrualEntryAdjuster(double cap) implements AccrualEntryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AccrualEntry item, double value) {
        return Math.min(value, cap);
    }
}
