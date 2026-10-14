package com.acme.finance.closeops.journal.reservation;

public record CapJournalReservationAdjuster(double cap) implements JournalReservationFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(JournalReservation item, double value) {
        return Math.min(value, cap);
    }
}
