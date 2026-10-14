package com.acme.finance.cashmgmt.pool.score;

/** One step of the pool reservation calculation. */
public interface PoolReservationFactor {
    String describe();

    double adjust(PoolReservation item, double value);
}
