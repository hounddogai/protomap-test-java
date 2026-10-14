package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingEntryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BillingEntryCodeLengthRule rule = new BillingEntryCodeLengthRule(120);
        BillingEntry item = BillingEntries.newBillingEntry("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
