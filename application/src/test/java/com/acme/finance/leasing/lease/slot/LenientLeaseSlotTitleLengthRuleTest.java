package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientLeaseSlotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LenientLeaseSlotTitleLengthRule rule = new LenientLeaseSlotTitleLengthRule(255);
        LenientLeaseSlot item = LenientLeaseSlots.newLenientLeaseSlot("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
