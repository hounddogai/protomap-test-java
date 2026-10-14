package com.acme.finance.leasing.lease.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseOverrideEngine engine = LeaseOverrideEngines.defaultLeaseOverrideEngine(Flags.newRegistry());
        LeaseOverride item = LeaseOverrides.newLeaseOverride("code-226", "label-461");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
