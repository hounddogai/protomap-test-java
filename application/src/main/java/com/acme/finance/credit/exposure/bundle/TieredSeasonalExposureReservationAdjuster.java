package com.acme.finance.credit.exposure.bundle;

import java.util.List;

public record TieredSeasonalExposureReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalExposureReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalExposureReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
