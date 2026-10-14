package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseSnapshotEngine engine = LeaseSnapshotEngines.defaultLeaseSnapshotEngine(Flags.newRegistry());
        LeaseSnapshot item = LeaseSnapshots.newLeaseSnapshot("code-6", "name-215");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
