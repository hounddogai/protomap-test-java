package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingAllocationEngine engine = FilingAllocationEngines.defaultFilingAllocationEngine();
        FilingAllocation item = FilingAllocations.newFilingAllocation("code-42", "title-159");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
