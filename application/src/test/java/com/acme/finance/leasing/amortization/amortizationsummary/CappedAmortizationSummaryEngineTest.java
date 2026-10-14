package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAmortizationSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedAmortizationSummaryEngine engine = CappedAmortizationSummaryEngines.defaultCappedAmortizationSummaryEngine();
        CappedAmortizationSummary item = CappedAmortizationSummaries.newCappedAmortizationSummary("code-959", "title-55");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
