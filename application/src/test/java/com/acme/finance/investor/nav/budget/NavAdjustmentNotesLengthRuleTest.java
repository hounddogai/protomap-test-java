package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavAdjustmentNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        NavAdjustmentNotesLengthRule rule = new NavAdjustmentNotesLengthRule(80);
        NavAdjustment item = NavAdjustments.newNavAdjustment("x", "y");
        item.setNotes("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
