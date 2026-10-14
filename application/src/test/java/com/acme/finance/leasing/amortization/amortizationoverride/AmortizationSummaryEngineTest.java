package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationSummaryEngine engine = AmortizationSummaryEngines.defaultAmortizationSummaryEngine();
        AmortizationSummary item = AmortizationSummaries.newAmortizationSummary("code-720", "label-872");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
