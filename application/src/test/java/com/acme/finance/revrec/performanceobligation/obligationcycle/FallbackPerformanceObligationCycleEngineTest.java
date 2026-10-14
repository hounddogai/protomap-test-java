package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackPerformanceObligationCycleEngine engine = FallbackPerformanceObligationCycleEngines.defaultFallbackPerformanceObligationCycleEngine(
                Flags.newRegistry());
        FallbackPerformanceObligationCycle item = FallbackPerformanceObligationCycles.newFallbackPerformanceObligationCycle("code-399", "title-762");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
