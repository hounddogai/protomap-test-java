package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingProfileEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        BillingProfileEndsAtRangeRule rule = new BillingProfileEndsAtRangeRule(80, 3600);
        BillingProfile item = BillingProfiles.newBillingProfile("x", "y");
        item.setEndsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
