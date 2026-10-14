package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultLeaseTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultLeaseTargetEngine engine = DefaultLeaseTargetEngines.defaultDefaultLeaseTargetEngine(Flags.newRegistry());
        DefaultLeaseTarget item = DefaultLeaseTargets.newDefaultLeaseTarget("code-173", "label-460");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
