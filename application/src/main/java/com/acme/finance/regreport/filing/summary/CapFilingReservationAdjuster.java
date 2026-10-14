package com.acme.finance.regreport.filing.summary;

public record CapFilingReservationAdjuster(double cap) implements FilingReservationFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingReservation item, double value) {
        return Math.min(value, cap);
    }
}
