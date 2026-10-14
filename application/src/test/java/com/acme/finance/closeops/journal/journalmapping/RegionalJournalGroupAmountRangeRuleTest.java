package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalJournalGroupAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        RegionalJournalGroupAmountRangeRule rule = new RegionalJournalGroupAmountRangeRule(4.6, 1219.7);
        RegionalJournalGroup item = RegionalJournalGroups.newRegionalJournalGroup("x", "y");
        item.setAmount(1221.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
