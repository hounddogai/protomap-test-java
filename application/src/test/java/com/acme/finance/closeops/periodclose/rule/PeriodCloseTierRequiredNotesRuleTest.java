package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseTierRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        PeriodCloseTierRequiredNotesRule rule = new PeriodCloseTierRequiredNotesRule("period close tier needs a value");
        PeriodCloseTier item = PeriodCloseTiers.newPeriodCloseTier("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
