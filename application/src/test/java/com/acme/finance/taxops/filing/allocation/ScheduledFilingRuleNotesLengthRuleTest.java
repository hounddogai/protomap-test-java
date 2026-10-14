package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledFilingRuleNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        ScheduledFilingRuleNotesLengthRule rule = new ScheduledFilingRuleNotesLengthRule(80);
        ScheduledFilingRule item = ScheduledFilingRules.newScheduledFilingRule("x", "y");
        item.setNotes("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
