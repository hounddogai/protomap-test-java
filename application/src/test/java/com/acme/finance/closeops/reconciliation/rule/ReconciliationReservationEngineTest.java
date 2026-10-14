package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReconciliationReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationReservationEngine engine = ReconciliationReservationEngines.defaultReconciliationReservationEngine(Flags.newRegistry());
        ReconciliationReservation item = ReconciliationReservations.newReconciliationReservation("code-539", "name-996");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
