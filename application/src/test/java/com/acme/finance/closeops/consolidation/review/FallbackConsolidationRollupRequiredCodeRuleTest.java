package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackConsolidationRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackConsolidationRollupRequiredCodeRule rule = new FallbackConsolidationRollupRequiredCodeRule("fallback consolidation rollup needs an entry");
        FallbackConsolidationRollup item = FallbackConsolidationRollups.newFallbackConsolidationRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
