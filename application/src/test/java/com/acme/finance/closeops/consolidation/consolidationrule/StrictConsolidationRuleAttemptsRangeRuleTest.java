package com.acme.finance.closeops.consolidation.consolidationrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictConsolidationRuleAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        StrictConsolidationRuleAttemptsRangeRule rule = new StrictConsolidationRuleAttemptsRangeRule(80, 255);
        StrictConsolidationRule item = StrictConsolidationRules.newStrictConsolidationRule("x", "y");
        item.setAttempts(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
