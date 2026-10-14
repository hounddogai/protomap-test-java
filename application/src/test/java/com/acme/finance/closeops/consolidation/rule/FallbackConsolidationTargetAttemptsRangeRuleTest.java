package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackConsolidationTargetAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        FallbackConsolidationTargetAttemptsRangeRule rule = new FallbackConsolidationTargetAttemptsRangeRule(16, 3600);
        FallbackConsolidationTarget item = FallbackConsolidationTargets.newFallbackConsolidationTarget("x", "y");
        item.setAttempts(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
