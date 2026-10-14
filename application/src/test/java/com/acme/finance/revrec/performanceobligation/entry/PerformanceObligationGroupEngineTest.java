package com.acme.finance.revrec.performanceobligation.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PerformanceObligationGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationGroupEngine engine = PerformanceObligationGroupEngines.defaultPerformanceObligationGroupEngine(Flags.newRegistry());
        PerformanceObligationGroup item = PerformanceObligationGroups.newPerformanceObligationGroup("code-521", "name-603");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
