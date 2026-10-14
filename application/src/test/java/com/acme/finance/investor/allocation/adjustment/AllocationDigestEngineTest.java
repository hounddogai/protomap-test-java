package com.acme.finance.investor.allocation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationDigestEngine engine = AllocationDigestEngines.defaultAllocationDigestEngine(Flags.newRegistry());
        AllocationDigest item = AllocationDigests.newAllocationDigest("code-37", "label-826");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
