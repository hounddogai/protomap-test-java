package com.acme.finance.revrec.performanceobligation.obligationledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalPerformanceObligationLedgerEngine engine = GlobalPerformanceObligationLedgerEngines.defaultGlobalPerformanceObligationLedgerEngine();
        GlobalPerformanceObligationLedger item = GlobalPerformanceObligationLedgers.newGlobalPerformanceObligationLedger("code-684", "title-121");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
