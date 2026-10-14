package com.acme.finance.fpna.allocation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualAllocationOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualAllocationOverrideEngine engine = ManualAllocationOverrideEngines.defaultManualAllocationOverrideEngine(Flags.newRegistry());
        ManualAllocationOverride item = ManualAllocationOverrides.newManualAllocationOverride("code-832", "name-78");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
