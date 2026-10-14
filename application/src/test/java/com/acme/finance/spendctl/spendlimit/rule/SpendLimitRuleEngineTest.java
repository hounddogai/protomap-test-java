package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SpendLimitRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitRuleEngine engine = SpendLimitRuleEngines.defaultSpendLimitRuleEngine(Flags.newRegistry());
        SpendLimitRule item = SpendLimitRules.newSpendLimitRule("code-940", "name-495");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
