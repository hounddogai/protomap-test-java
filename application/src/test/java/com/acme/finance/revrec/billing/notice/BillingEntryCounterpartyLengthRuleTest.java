package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingEntryCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        BillingEntryCounterpartyLengthRule rule = new BillingEntryCounterpartyLengthRule(120);
        BillingEntry item = BillingEntries.newBillingEntry("x", "y");
        item.setCounterparty("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
