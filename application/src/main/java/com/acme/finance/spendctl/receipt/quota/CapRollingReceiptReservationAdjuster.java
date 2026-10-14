package com.acme.finance.spendctl.receipt.quota;

public record CapRollingReceiptReservationAdjuster(double cap) implements RollingReceiptReservationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingReceiptReservation item, double value) {
        return Math.min(value, cap);
    }
}
