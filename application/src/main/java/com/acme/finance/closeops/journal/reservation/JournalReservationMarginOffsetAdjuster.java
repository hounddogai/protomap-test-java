package com.acme.finance.closeops.journal.reservation;

public record JournalReservationMarginOffsetAdjuster(double weight) implements JournalReservationFactor {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(JournalReservation item, double value) {
        return value + item.getMargin() * weight;
    }
}
