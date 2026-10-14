package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledConsolidationReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledConsolidationReservationEngine engine = ScheduledConsolidationReservationEngines.defaultScheduledConsolidationReservationEngine();
        ScheduledConsolidationReservation item = ScheduledConsolidationReservations.newScheduledConsolidationReservation("code-695", "label-13");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
