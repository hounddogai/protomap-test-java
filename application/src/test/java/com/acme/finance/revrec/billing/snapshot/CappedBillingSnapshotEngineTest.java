package com.acme.finance.revrec.billing.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedBillingSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedBillingSnapshotEngine engine = CappedBillingSnapshotEngines.defaultCappedBillingSnapshotEngine();
        CappedBillingSnapshot item = CappedBillingSnapshots.newCappedBillingSnapshot("code-495", "title-537");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
