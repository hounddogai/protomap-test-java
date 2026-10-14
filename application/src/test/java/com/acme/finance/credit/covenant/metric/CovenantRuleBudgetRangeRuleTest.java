package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantRuleBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        CovenantRuleBudgetRangeRule rule = new CovenantRuleBudgetRangeRule(7.1, 3310.5);
        CovenantRule item = CovenantRules.newCovenantRule("x", "y");
        item.setBudget(3312.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
