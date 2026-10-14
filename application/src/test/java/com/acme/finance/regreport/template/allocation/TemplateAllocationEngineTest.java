package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateAllocationEngine engine = TemplateAllocationEngines.defaultTemplateAllocationEngine(Flags.newRegistry());
        TemplateAllocation item = TemplateAllocations.newTemplateAllocation("code-893", "title-892");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
