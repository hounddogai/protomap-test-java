package com.acme.finance.regreport.filing.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingMappingNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        FilingMappingNotesLengthRule rule = new FilingMappingNotesLengthRule(120);
        FilingMapping item = FilingMappings.newFilingMapping("x", "y");
        item.setNotes("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
