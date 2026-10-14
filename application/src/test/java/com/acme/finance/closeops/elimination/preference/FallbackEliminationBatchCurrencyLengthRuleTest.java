package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackEliminationBatchCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        FallbackEliminationBatchCurrencyLengthRule rule = new FallbackEliminationBatchCurrencyLengthRule(3600);
        FallbackEliminationBatch item = FallbackEliminationBatches.newFallbackEliminationBatch("x", "y");
        item.setCurrency("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
