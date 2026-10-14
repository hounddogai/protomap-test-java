package com.acme.finance.leasing.lease.leaserollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredLeaseRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredLeaseRollupEngine engine = TieredLeaseRollupEngines.defaultTieredLeaseRollupEngine(Flags.newRegistry());
        TieredLeaseRollup item = TieredLeaseRollups.newTieredLeaseRollup("code-854", "name-200");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
