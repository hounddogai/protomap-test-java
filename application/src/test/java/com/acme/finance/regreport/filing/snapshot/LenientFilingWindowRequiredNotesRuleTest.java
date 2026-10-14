package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientFilingWindowRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        LenientFilingWindowRequiredNotesRule rule = new LenientFilingWindowRequiredNotesRule("lenient filing window needs a value");
        LenientFilingWindow item = LenientFilingWindows.newLenientFilingWindow("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
