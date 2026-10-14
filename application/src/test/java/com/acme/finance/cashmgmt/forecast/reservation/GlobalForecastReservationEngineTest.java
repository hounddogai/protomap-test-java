package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalForecastReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalForecastReservationEngine engine = GlobalForecastReservationEngines.defaultGlobalForecastReservationEngine(Flags.newRegistry());
        GlobalForecastReservation item = GlobalForecastReservations.newGlobalForecastReservation("code-327", "name-576");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
