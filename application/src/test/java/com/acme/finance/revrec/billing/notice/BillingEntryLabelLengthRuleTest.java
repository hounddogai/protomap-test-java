package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingEntryLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BillingEntryLabelLengthRule rule = new BillingEntryLabelLengthRule(1000);
        BillingEntry item = BillingEntries.newBillingEntry("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
