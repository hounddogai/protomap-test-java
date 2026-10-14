package com.acme.finance.investor.capitalcall.request;

public record PercentSeasonalCapitalCallReservationAdjuster(
        double percent) implements SeasonalCapitalCallReservationFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalCapitalCallReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
