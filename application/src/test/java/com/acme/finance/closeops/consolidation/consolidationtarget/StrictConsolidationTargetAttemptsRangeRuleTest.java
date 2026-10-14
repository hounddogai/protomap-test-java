package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictConsolidationTargetAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        StrictConsolidationTargetAttemptsRangeRule rule = new StrictConsolidationTargetAttemptsRangeRule(64, 80);
        StrictConsolidationTarget item = StrictConsolidationTargets.newStrictConsolidationTarget("x", "y");
        item.setAttempts(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
