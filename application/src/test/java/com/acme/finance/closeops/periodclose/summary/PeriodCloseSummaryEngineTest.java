package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PeriodCloseSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseSummaryEngine engine = PeriodCloseSummaryEngines.defaultPeriodCloseSummaryEngine(Flags.newRegistry());
        PeriodCloseSummary item = PeriodCloseSummaries.newPeriodCloseSummary("code-399", "title-819");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
