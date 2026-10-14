package com.acme.finance.closeops.journal.reservation;

public record PercentJournalReservationAdjuster(double percent) implements JournalReservationFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
