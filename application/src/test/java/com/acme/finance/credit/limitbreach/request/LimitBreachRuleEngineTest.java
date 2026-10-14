package com.acme.finance.credit.limitbreach.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LimitBreachRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LimitBreachRuleEngine engine = LimitBreachRuleEngines.defaultLimitBreachRuleEngine(Flags.newRegistry());
        LimitBreachRule item = LimitBreachRules.newLimitBreachRule("code-6", "title-334");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
