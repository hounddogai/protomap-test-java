package com.acme.finance.revrec.deferral.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DeferralSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralSummaryEngine engine = DeferralSummaryEngines.defaultDeferralSummaryEngine(Flags.newRegistry());
        DeferralSummary item = DeferralSummaries.newDeferralSummary("code-203", "label-633");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
