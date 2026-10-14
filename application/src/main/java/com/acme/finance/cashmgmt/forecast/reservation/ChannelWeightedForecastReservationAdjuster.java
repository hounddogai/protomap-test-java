package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.Map;

public record ChannelWeightedForecastReservationAdjuster(
        Map<String, Double> factors) implements WeightedForecastReservationFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(WeightedForecastReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
