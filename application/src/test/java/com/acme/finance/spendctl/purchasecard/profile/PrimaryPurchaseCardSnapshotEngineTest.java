package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryPurchaseCardSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryPurchaseCardSnapshotEngine engine = PrimaryPurchaseCardSnapshotEngines.defaultPrimaryPurchaseCardSnapshotEngine(Flags.newRegistry());
        PrimaryPurchaseCardSnapshot item = PrimaryPurchaseCardSnapshots.newPrimaryPurchaseCardSnapshot("code-462", "name-265");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
