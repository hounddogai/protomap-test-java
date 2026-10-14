package com.acme.finance.investor.capitalcall.request;

public record CapSeasonalCapitalCallReservationAdjuster(double cap) implements SeasonalCapitalCallReservationFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalCapitalCallReservation item, double value) {
        return Math.min(value, cap);
    }
}
