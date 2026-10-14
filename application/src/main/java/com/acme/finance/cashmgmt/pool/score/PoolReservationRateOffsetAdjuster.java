package com.acme.finance.cashmgmt.pool.score;

public record PoolReservationRateOffsetAdjuster(double weight) implements PoolReservationFactor {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(PoolReservation item, double value) {
        return value + item.getRate() * weight;
    }
}
