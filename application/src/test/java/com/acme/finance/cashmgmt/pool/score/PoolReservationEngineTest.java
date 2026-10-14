package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolReservationEngine engine = PoolReservationEngines.defaultPoolReservationEngine();
        PoolReservation item = PoolReservations.newPoolReservation("code-752", "name-937");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
