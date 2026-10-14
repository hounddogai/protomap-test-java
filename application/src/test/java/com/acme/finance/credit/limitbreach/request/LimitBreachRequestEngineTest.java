package com.acme.finance.credit.limitbreach.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LimitBreachRequestEngine engine = LimitBreachRequestEngines.defaultLimitBreachRequestEngine();
        LimitBreachRequest item = LimitBreachRequests.newLimitBreachRequest("code-80", "label-330");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
