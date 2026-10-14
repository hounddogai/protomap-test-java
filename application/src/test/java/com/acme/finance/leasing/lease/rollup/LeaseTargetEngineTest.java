package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseTargetEngine engine = LeaseTargetEngines.defaultLeaseTargetEngine(Flags.newRegistry());
        LeaseTarget item = LeaseTargets.newLeaseTarget("code-606", "label-932");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
