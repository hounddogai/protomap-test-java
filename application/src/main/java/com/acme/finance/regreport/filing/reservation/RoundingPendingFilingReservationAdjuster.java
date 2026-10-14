package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingFilingReservationAdjuster(double step) implements PendingFilingReservationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingFilingReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
