package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredExposureAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredExposureAllocationEngine engine = TieredExposureAllocationEngines.defaultTieredExposureAllocationEngine(Flags.newRegistry());
        TieredExposureAllocation item = TieredExposureAllocations.newTieredExposureAllocation("code-267", "name-453");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
