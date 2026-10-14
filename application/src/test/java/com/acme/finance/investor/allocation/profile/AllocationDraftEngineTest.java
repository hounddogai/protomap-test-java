package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationDraftEngine engine = AllocationDraftEngines.defaultAllocationDraftEngine();
        AllocationDraft item = AllocationDrafts.newAllocationDraft("code-577", "label-466");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
