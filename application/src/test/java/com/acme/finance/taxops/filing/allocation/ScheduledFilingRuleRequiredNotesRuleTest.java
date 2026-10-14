package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledFilingRuleRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        ScheduledFilingRuleRequiredNotesRule rule = new ScheduledFilingRuleRequiredNotesRule("scheduled filing rule needs a value");
        ScheduledFilingRule item = ScheduledFilingRules.newScheduledFilingRule("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
