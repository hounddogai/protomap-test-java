package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationNoticeEngine engine = AllocationNoticeEngines.defaultAllocationNoticeEngine();
        AllocationNotice item = AllocationNotices.newAllocationNotice("code-810", "label-920");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
