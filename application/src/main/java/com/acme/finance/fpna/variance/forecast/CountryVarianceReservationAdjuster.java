package com.acme.finance.fpna.variance.forecast;

import java.util.Map;

public record CountryVarianceReservationAdjuster(Map<String, Double> factors) implements VarianceReservationModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(VarianceReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
