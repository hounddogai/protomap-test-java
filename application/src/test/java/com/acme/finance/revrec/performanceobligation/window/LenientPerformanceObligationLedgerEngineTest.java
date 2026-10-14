package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientPerformanceObligationLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientPerformanceObligationLedgerEngine engine = LenientPerformanceObligationLedgerEngines.defaultLenientPerformanceObligationLedgerEngine(
                Flags.newRegistry());
        LenientPerformanceObligationLedger item = LenientPerformanceObligationLedgers.newLenientPerformanceObligationLedger("code-524", "label-806");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
