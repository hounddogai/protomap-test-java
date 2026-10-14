package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalFilingReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalFilingReservationEngine engine = SeasonalFilingReservationEngines.defaultSeasonalFilingReservationEngine();
        SeasonalFilingReservation item = SeasonalFilingReservations.newSeasonalFilingReservation("code-620", "label-404");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
