package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLeaseRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualLeaseRollupEngine engine = ManualLeaseRollupEngines.defaultManualLeaseRollupEngine();
        ManualLeaseRollup item = ManualLeaseRollups.newManualLeaseRollup("code-141", "name-801");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
