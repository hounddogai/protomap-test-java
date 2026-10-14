package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalJournalGroupWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        RegionalJournalGroupWeightRangeRule rule = new RegionalJournalGroupWeightRangeRule(1.4, 1204.4);
        RegionalJournalGroup item = RegionalJournalGroups.newRegionalJournalGroup("x", "y");
        item.setWeight(1205.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
