package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingProfilePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        BillingProfilePhoneLengthRule rule = new BillingProfilePhoneLengthRule(1000);
        BillingProfile item = BillingProfiles.newBillingProfile("x", "y");
        item.setPhone("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
