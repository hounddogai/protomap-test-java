package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientFilingWindowNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        LenientFilingWindowNotesLengthRule rule = new LenientFilingWindowNotesLengthRule(120);
        LenientFilingWindow item = LenientFilingWindows.newLenientFilingWindow("x", "y");
        item.setNotes("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
