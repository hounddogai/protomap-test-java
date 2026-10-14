package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationBatchEngine engine = AmortizationBatchEngines.defaultAmortizationBatchEngine();
        AmortizationBatch item = AmortizationBatches.newAmortizationBatch("code-607", "title-196");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
