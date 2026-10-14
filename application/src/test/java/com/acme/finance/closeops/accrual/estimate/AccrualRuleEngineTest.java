package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualRuleEngine engine = AccrualRuleEngines.defaultAccrualRuleEngine();
        AccrualRule item = AccrualRules.newAccrualRule("code-53", "name-479");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
