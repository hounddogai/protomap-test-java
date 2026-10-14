package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictBillingSlotRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        StrictBillingSlotRequiredExternalRefRule rule = new StrictBillingSlotRequiredExternalRefRule("strict billing slot needs this field");
        StrictBillingSlot item = StrictBillingSlots.newStrictBillingSlot("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
