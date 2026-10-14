package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalAssignmentFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        JournalAssignmentFxRateRangeRule rule = new JournalAssignmentFxRateRangeRule(0.0, 3798.7);
        JournalAssignment item = JournalAssignments.newJournalAssignment("x", "y");
        item.setFxRate(3800.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
