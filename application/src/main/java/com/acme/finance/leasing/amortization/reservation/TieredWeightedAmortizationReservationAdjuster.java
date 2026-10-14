package com.acme.finance.leasing.amortization.reservation;

import java.util.List;

public record TieredWeightedAmortizationReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedAmortizationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedAmortizationReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
