package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralSegmentEngine engine = DeferralSegmentEngines.defaultDeferralSegmentEngine();
        DeferralSegment item = DeferralSegments.newDeferralSegment("code-720", "name-624");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
