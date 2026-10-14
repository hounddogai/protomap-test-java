package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackConsolidationTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackConsolidationTargetRequiredCodeRule rule = new FallbackConsolidationTargetRequiredCodeRule("fallback consolidation target needs an entry");
        FallbackConsolidationTarget item = FallbackConsolidationTargets.newFallbackConsolidationTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
