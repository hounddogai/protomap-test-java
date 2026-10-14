package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingEntryRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BillingEntryRequiredLabelRule rule = new BillingEntryRequiredLabelRule("billing entry needs this field");
        BillingEntry item = BillingEntries.newBillingEntry("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
