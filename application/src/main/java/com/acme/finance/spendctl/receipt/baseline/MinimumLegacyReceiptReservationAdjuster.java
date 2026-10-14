package com.acme.finance.spendctl.receipt.baseline;

public record MinimumLegacyReceiptReservationAdjuster(double minimum) implements LegacyReceiptReservationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyReceiptReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
