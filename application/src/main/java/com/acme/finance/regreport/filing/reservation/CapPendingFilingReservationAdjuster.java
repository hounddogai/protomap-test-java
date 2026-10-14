package com.acme.finance.regreport.filing.reservation;

public record CapPendingFilingReservationAdjuster(double cap) implements PendingFilingReservationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingFilingReservation item, double value) {
        return Math.min(value, cap);
    }
}
