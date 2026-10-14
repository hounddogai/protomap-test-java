package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictBillingSlotPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        StrictBillingSlotPhoneLengthRule rule = new StrictBillingSlotPhoneLengthRule(32);
        StrictBillingSlot item = StrictBillingSlots.newStrictBillingSlot("x", "y");
        item.setPhone("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
