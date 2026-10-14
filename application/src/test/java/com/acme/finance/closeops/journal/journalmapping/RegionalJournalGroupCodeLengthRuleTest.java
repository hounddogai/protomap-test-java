package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalJournalGroupCodeLengthRule rule = new RegionalJournalGroupCodeLengthRule(86400);
        RegionalJournalGroup item = RegionalJournalGroups.newRegionalJournalGroup("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
