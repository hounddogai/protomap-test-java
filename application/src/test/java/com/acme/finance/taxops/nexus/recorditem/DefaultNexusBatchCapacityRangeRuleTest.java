package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultNexusBatchCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        DefaultNexusBatchCapacityRangeRule rule = new DefaultNexusBatchCapacityRangeRule(32, 80);
        DefaultNexusBatch item = DefaultNexusBatches.newDefaultNexusBatch("x", "y");
        item.setCapacity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
