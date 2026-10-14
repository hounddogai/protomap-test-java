package com.acme.finance.revrec.billing.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BillingSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingSnapshotEngine engine = BillingSnapshotEngines.defaultBillingSnapshotEngine(Flags.newRegistry());
        BillingSnapshot item = BillingSnapshots.newBillingSnapshot("code-112", "label-233");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
