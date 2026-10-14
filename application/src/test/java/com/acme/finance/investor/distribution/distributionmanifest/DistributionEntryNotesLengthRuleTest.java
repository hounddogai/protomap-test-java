package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionEntryNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        DistributionEntryNotesLengthRule rule = new DistributionEntryNotesLengthRule(1000);
        DistributionEntry item = DistributionEntries.newDistributionEntry("x", "y");
        item.setNotes("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
