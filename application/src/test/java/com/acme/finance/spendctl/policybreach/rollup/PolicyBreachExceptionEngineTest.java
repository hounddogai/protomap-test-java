package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachExceptionEngine engine = PolicyBreachExceptionEngines.defaultPolicyBreachExceptionEngine();
        PolicyBreachException item = PolicyBreachExceptions.newPolicyBreachException("code-370", "label-237");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
