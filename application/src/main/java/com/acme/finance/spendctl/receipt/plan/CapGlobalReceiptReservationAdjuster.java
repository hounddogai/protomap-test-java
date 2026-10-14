package com.acme.finance.spendctl.receipt.plan;

public record CapGlobalReceiptReservationAdjuster(double cap) implements GlobalReceiptReservationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalReceiptReservation item, double value) {
        return Math.min(value, cap);
    }
}
