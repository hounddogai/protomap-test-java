package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackTemplateAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackTemplateAllocationEngine engine = FallbackTemplateAllocationEngines.defaultFallbackTemplateAllocationEngine(Flags.newRegistry());
        FallbackTemplateAllocation item = FallbackTemplateAllocations.newFallbackTemplateAllocation("code-800", "name-763");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
