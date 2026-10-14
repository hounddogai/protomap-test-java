package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalAssignmentDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        JournalAssignmentDiscountRangeRule rule = new JournalAssignmentDiscountRangeRule(9.7, 2086.6);
        JournalAssignment item = JournalAssignments.newJournalAssignment("x", "y");
        item.setDiscount(2088.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
