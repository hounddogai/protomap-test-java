package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackConsolidationTargetTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        FallbackConsolidationTargetTitleLengthRule rule = new FallbackConsolidationTargetTitleLengthRule(120);
        FallbackConsolidationTarget item = FallbackConsolidationTargets.newFallbackConsolidationTarget("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
