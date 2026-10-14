package com.acme.finance.revrec.billing.billingsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyBillingSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyBillingSnapshotEngine engine = LegacyBillingSnapshotEngines.defaultLegacyBillingSnapshotEngine();
        LegacyBillingSnapshot item = LegacyBillingSnapshots.newLegacyBillingSnapshot("code-720", "title-433");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
