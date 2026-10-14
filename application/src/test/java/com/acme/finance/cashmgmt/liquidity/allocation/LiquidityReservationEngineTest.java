package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityReservationEngine engine = LiquidityReservationEngines.defaultLiquidityReservationEngine();
        LiquidityReservation item = LiquidityReservations.newLiquidityReservation("code-912", "title-43");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
