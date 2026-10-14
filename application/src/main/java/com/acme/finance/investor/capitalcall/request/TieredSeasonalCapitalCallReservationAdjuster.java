package com.acme.finance.investor.capitalcall.request;

import java.util.List;

public record TieredSeasonalCapitalCallReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalCapitalCallReservationFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalCapitalCallReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
