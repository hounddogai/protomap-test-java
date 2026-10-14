package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalGroupRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        RegionalJournalGroupRequiredInvoiceRefRule rule = new RegionalJournalGroupRequiredInvoiceRefRule("regional journal group needs a value");
        RegionalJournalGroup item = RegionalJournalGroups.newRegionalJournalGroup("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
