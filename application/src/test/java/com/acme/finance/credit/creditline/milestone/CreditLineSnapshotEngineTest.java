package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineSnapshotEngine engine = CreditLineSnapshotEngines.defaultCreditLineSnapshotEngine();
        CreditLineSnapshot item = CreditLineSnapshots.newCreditLineSnapshot("code-355", "name-960");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
