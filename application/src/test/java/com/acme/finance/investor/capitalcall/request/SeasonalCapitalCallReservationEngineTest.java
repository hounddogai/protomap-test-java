package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalCapitalCallReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalCapitalCallReservationEngine engine = SeasonalCapitalCallReservationEngines.defaultSeasonalCapitalCallReservationEngine(Flags.newRegistry());
        SeasonalCapitalCallReservation item = SeasonalCapitalCallReservations.newSeasonalCapitalCallReservation("code-670", "name-509");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
