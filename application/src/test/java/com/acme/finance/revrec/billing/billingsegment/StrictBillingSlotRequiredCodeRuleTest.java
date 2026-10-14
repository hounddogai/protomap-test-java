package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictBillingSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictBillingSlotRequiredCodeRule rule = new StrictBillingSlotRequiredCodeRule("strict billing slot needs this field");
        StrictBillingSlot item = StrictBillingSlots.newStrictBillingSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
