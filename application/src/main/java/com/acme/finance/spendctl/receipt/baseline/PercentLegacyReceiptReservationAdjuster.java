package com.acme.finance.spendctl.receipt.baseline;

public record PercentLegacyReceiptReservationAdjuster(double percent) implements LegacyReceiptReservationStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyReceiptReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
