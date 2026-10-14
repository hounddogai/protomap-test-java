package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackEliminationBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackEliminationBatchRequiredCodeRule rule = new FallbackEliminationBatchRequiredCodeRule("fallback elimination batch needs a value");
        FallbackEliminationBatch item = FallbackEliminationBatches.newFallbackEliminationBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
