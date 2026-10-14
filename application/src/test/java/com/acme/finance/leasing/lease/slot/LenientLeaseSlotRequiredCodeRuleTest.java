package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientLeaseSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientLeaseSlotRequiredCodeRule rule = new LenientLeaseSlotRequiredCodeRule("lenient lease slot needs this field");
        LenientLeaseSlot item = LenientLeaseSlots.newLenientLeaseSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
