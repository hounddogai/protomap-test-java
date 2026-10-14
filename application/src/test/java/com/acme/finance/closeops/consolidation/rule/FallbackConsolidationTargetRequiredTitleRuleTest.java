package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackConsolidationTargetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FallbackConsolidationTargetRequiredTitleRule rule = new FallbackConsolidationTargetRequiredTitleRule("fallback consolidation target needs a value");
        FallbackConsolidationTarget item = FallbackConsolidationTargets.newFallbackConsolidationTarget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
