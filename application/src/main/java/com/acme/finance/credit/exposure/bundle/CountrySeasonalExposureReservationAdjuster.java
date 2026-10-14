package com.acme.finance.credit.exposure.bundle;

import java.util.Map;

public record CountrySeasonalExposureReservationAdjuster(
        Map<String, Double> factors) implements SeasonalExposureReservationAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(SeasonalExposureReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
