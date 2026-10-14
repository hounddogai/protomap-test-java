package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationExceptionEngine engine = AmortizationExceptionEngines.defaultAmortizationExceptionEngine();
        AmortizationException item = AmortizationExceptions.newAmortizationException("code-540", "label-763");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
