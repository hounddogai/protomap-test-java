package com.acme.finance.spendctl.receipt.baseline;

public record CapLegacyReceiptReservationAdjuster(double cap) implements LegacyReceiptReservationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyReceiptReservation item, double value) {
        return Math.min(value, cap);
    }
}
