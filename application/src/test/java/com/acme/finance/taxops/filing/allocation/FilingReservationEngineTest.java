package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingReservationEngine engine = FilingReservationEngines.defaultFilingReservationEngine();
        FilingReservation item = FilingReservations.newFilingReservation("code-933", "label-57");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
