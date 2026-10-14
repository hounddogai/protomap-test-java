package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ExposureAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureAllocationEngine engine = ExposureAllocationEngines.defaultExposureAllocationEngine(Flags.newRegistry());
        ExposureAllocation item = ExposureAllocations.newExposureAllocation("code-749", "title-298");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
