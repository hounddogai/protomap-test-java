package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedForecastReservationAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedForecastReservationFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedForecastReservation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
