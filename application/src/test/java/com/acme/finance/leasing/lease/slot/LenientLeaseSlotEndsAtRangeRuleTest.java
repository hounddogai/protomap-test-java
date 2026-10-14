package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientLeaseSlotEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        LenientLeaseSlotEndsAtRangeRule rule = new LenientLeaseSlotEndsAtRangeRule(16, 80);
        LenientLeaseSlot item = LenientLeaseSlots.newLenientLeaseSlot("x", "y");
        item.setEndsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
