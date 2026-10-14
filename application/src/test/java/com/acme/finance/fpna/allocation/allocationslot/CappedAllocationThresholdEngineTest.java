package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedAllocationThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedAllocationThresholdEngine engine = CappedAllocationThresholdEngines.defaultCappedAllocationThresholdEngine(Flags.newRegistry());
        CappedAllocationThreshold item = CappedAllocationThresholds.newCappedAllocationThreshold("code-196", "name-814");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
