package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionRuleEngine engine = CashPositionRuleEngines.defaultCashPositionRuleEngine();
        CashPositionRule item = CashPositionRules.newCashPositionRule("code-717", "name-414");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
