package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolReservationAdjuster(double step) implements PoolReservationFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
