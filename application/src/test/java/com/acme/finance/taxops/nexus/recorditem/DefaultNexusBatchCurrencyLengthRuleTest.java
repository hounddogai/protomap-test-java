package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultNexusBatchCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        DefaultNexusBatchCurrencyLengthRule rule = new DefaultNexusBatchCurrencyLengthRule(1000);
        DefaultNexusBatch item = DefaultNexusBatches.newDefaultNexusBatch("x", "y");
        item.setCurrency("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
