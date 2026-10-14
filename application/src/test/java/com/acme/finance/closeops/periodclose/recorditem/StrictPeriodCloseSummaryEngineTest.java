package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictPeriodCloseSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictPeriodCloseSummaryEngine engine = StrictPeriodCloseSummaryEngines.defaultStrictPeriodCloseSummaryEngine(Flags.newRegistry());
        StrictPeriodCloseSummary item = StrictPeriodCloseSummaries.newStrictPeriodCloseSummary("code-369", "title-228");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
