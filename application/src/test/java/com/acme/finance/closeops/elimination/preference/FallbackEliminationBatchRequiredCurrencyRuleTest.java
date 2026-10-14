package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackEliminationBatchRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        FallbackEliminationBatchRequiredCurrencyRule rule = new FallbackEliminationBatchRequiredCurrencyRule("fallback elimination batch needs a value");
        FallbackEliminationBatch item = FallbackEliminationBatches.newFallbackEliminationBatch("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
