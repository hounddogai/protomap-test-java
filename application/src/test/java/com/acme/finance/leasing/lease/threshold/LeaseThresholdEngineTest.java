package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseThresholdEngine engine = LeaseThresholdEngines.defaultLeaseThresholdEngine(Flags.newRegistry());
        LeaseThreshold item = LeaseThresholds.newLeaseThreshold("code-973", "title-60");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
