package com.acme.finance.closeops.accrual.notice;

public record CapAccrualAdjustmentAdjuster(double cap) implements AccrualAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AccrualAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
