package com.acme.finance.spendctl.spendlimit.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredSpendLimitRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredSpendLimitRuleEngine engine = TieredSpendLimitRuleEngines.defaultTieredSpendLimitRuleEngine();
        TieredSpendLimitRule item = TieredSpendLimitRules.newTieredSpendLimitRule("code-11", "name-654");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
