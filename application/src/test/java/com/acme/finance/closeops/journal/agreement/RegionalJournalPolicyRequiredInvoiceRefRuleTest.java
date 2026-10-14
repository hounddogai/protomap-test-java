package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalPolicyRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        RegionalJournalPolicyRequiredInvoiceRefRule rule = new RegionalJournalPolicyRequiredInvoiceRefRule("regional journal policy needs this field");
        RegionalJournalPolicy item = RegionalJournalPolicies.newRegionalJournalPolicy("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
