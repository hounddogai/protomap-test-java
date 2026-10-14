package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalExposureReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalExposureReservationEngine engine = SeasonalExposureReservationEngines.defaultSeasonalExposureReservationEngine();
        SeasonalExposureReservation item = SeasonalExposureReservations.newSeasonalExposureReservation("code-210", "title-355");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
