package com.acme.finance.fpna.allocation.allocationoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationDigestEngine engine = AllocationDigestEngines.defaultAllocationDigestEngine();
        AllocationDigest item = AllocationDigests.newAllocationDigest("code-423", "title-892");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
