package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseTierCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        LeaseTierCreatedAtRangeRule rule = new LeaseTierCreatedAtRangeRule(32, 64);
        LeaseTier item = LeaseTiers.newLeaseTier("x", "y");
        item.setCreatedAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
