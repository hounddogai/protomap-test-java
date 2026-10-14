package com.acme.finance.investor.capitalcall.request;

public record MinimumSeasonalCapitalCallReservationAdjuster(
        double minimum) implements SeasonalCapitalCallReservationFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalCapitalCallReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
