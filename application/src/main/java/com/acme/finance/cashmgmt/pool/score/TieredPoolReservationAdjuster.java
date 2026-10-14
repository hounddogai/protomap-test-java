package com.acme.finance.cashmgmt.pool.score;

import java.util.List;

public record TieredPoolReservationAdjuster(List<Double> bounds, List<Double> rates) implements PoolReservationFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PoolReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
