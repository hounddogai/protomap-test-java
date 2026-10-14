package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientLeaseSlotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LenientLeaseSlotRequiredTitleRule rule = new LenientLeaseSlotRequiredTitleRule("lenient lease slot needs this field");
        LenientLeaseSlot item = LenientLeaseSlots.newLenientLeaseSlot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
