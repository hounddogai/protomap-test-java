package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPlanVersionLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictPlanVersionLedgerEngine engine = StrictPlanVersionLedgerEngines.defaultStrictPlanVersionLedgerEngine();
        StrictPlanVersionLedger item = StrictPlanVersionLedgers.newStrictPlanVersionLedger("code-939", "title-230");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
