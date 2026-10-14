package com.acme.finance.cashmgmt.pool.score;

public final class PoolReservations {
    private PoolReservations() {}

    /** Starts a pool reservation in status new. */
    public static PoolReservation newPoolReservation(String code, String name) {
        return new PoolReservation(code, name, 0, 0.0, "", "", 0.0, "", "", "", false, PoolReservationStatus.NEW);
    }
}
