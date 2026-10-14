package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PerformanceObligationDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationDraftEngine engine = PerformanceObligationDraftEngines.defaultPerformanceObligationDraftEngine(Flags.newRegistry());
        PerformanceObligationDraft item = PerformanceObligationDrafts.newPerformanceObligationDraft("code-208", "name-71");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
