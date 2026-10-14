package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAllocationNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictAllocationNoticeEngine engine = StrictAllocationNoticeEngines.defaultStrictAllocationNoticeEngine();
        StrictAllocationNotice item = StrictAllocationNotices.newStrictAllocationNotice("code-191", "label-124");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
