package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseSlotUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        LeaseSlotUpdatedAtRangeRule rule = new LeaseSlotUpdatedAtRangeRule(32, 64);
        LeaseSlot item = LeaseSlots.newLeaseSlot("x", "y");
        item.setUpdatedAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
