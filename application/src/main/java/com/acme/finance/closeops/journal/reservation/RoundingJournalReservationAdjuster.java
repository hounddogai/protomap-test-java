package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingJournalReservationAdjuster(double step) implements JournalReservationFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(JournalReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
