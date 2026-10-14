package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingEntryRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        BillingEntryRequiredCounterpartyRule rule = new BillingEntryRequiredCounterpartyRule("billing entry needs an entry");
        BillingEntry item = BillingEntries.newBillingEntry("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
