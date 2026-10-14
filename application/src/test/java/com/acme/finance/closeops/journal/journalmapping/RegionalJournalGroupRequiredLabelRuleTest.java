package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalGroupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RegionalJournalGroupRequiredLabelRule rule = new RegionalJournalGroupRequiredLabelRule("regional journal group needs a value");
        RegionalJournalGroup item = RegionalJournalGroups.newRegionalJournalGroup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
