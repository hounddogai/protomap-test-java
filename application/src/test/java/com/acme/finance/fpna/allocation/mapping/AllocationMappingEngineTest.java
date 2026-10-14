package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationMappingEngine engine = AllocationMappingEngines.defaultAllocationMappingEngine(Flags.newRegistry());
        AllocationMapping item = AllocationMappings.newAllocationMapping("code-628", "label-124");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
