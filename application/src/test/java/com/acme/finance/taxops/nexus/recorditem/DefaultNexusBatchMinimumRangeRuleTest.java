package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultNexusBatchMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        DefaultNexusBatchMinimumRangeRule rule = new DefaultNexusBatchMinimumRangeRule(3.2, 4368.5);
        DefaultNexusBatch item = DefaultNexusBatches.newDefaultNexusBatch("x", "y");
        item.setMinimum(4370.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
