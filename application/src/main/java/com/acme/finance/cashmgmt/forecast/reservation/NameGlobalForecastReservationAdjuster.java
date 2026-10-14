package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.Map;

public record NameGlobalForecastReservationAdjuster(
        Map<String, Double> factors) implements GlobalForecastReservationAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(GlobalForecastReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
