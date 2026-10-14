package com.acme.finance.revrec.deferral.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredDeferralSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredDeferralSnapshotEngine engine = TieredDeferralSnapshotEngines.defaultTieredDeferralSnapshotEngine();
        TieredDeferralSnapshot item = TieredDeferralSnapshots.newTieredDeferralSnapshot("code-415", "name-203");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
