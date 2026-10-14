package com.acme.finance.closeops.accrual.notice;

public record CapAccrualWindowAdjuster(double cap) implements AccrualWindowStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AccrualWindow item, double value) {
        return Math.min(value, cap);
    }
}
