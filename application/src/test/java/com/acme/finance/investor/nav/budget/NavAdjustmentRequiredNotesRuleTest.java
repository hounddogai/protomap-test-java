package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavAdjustmentRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        NavAdjustmentRequiredNotesRule rule = new NavAdjustmentRequiredNotesRule("nav adjustment needs an entry");
        NavAdjustment item = NavAdjustments.newNavAdjustment("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
