package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientFilingRuleNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        LenientFilingRuleNotesLengthRule rule = new LenientFilingRuleNotesLengthRule(80);
        LenientFilingRule item = LenientFilingRules.newLenientFilingRule("x", "y");
        item.setNotes("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
