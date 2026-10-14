package com.acme.finance.investor.capitalcall.cycle;

public record CapCapitalCallReservationAdjuster(double cap) implements CapitalCallReservationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CapitalCallReservation item, double value) {
        return Math.min(value, cap);
    }
}
