package com.acme.finance.fpna.variance.forecast;

import java.util.List;

public record TieredVarianceReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements VarianceReservationModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VarianceReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
