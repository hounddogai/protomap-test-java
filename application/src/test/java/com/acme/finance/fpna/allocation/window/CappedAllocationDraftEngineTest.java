package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAllocationDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedAllocationDraftEngine engine = CappedAllocationDraftEngines.defaultCappedAllocationDraftEngine();
        CappedAllocationDraft item = CappedAllocationDrafts.newCappedAllocationDraft("code-23", "title-965");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
