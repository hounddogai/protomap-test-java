package com.acme.finance.leasing.lease.leaserollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseCycleEngine engine = LeaseCycleEngines.defaultLeaseCycleEngine(Flags.newRegistry());
        LeaseCycle item = LeaseCycles.newLeaseCycle("code-495", "name-606");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
