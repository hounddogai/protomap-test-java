package com.acme.finance.taxops.filing.allocation;

public record CapFilingReservationAdjuster(double cap) implements FilingReservationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingReservation item, double value) {
        return Math.min(value, cap);
    }
}
