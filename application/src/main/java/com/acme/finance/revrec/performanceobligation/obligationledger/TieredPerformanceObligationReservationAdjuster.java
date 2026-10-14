package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.List;

public record TieredPerformanceObligationReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PerformanceObligationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PerformanceObligationReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
