package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedSpendLimitRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedSpendLimitRuleEngine engine = WeightedSpendLimitRuleEngines.defaultWeightedSpendLimitRuleEngine();
        WeightedSpendLimitRule item = WeightedSpendLimitRules.newWeightedSpendLimitRule("code-298", "label-316");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
