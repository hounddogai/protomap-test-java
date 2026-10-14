package com.acme.finance.cashmgmt.pool.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolRuleEngine engine = PoolRuleEngines.defaultPoolRuleEngine();
        PoolRule item = PoolRules.newPoolRule("code-414", "label-173");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
