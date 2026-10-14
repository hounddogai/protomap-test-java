package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictBillingSlotPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        StrictBillingSlotPriorityRangeRule rule = new StrictBillingSlotPriorityRangeRule(64, 86400);
        StrictBillingSlot item = StrictBillingSlots.newStrictBillingSlot("x", "y");
        item.setPriority(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
