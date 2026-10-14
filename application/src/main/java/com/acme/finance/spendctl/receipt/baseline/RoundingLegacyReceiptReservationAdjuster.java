package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyReceiptReservationAdjuster(double step) implements LegacyReceiptReservationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyReceiptReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
