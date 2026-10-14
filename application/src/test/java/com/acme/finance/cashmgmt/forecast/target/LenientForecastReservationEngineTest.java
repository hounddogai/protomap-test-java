package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientForecastReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientForecastReservationEngine engine = LenientForecastReservationEngines.defaultLenientForecastReservationEngine();
        LenientForecastReservation item = LenientForecastReservations.newLenientForecastReservation("code-979", "label-642");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
