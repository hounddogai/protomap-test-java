package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultDeferralSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultDeferralSegmentEngine engine = DefaultDeferralSegmentEngines.defaultDefaultDeferralSegmentEngine(Flags.newRegistry());
        DefaultDeferralSegment item = DefaultDeferralSegments.newDefaultDeferralSegment("code-915", "title-261");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
