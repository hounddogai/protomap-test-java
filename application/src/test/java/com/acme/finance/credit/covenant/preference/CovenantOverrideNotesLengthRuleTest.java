package com.acme.finance.credit.covenant.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantOverrideNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        CovenantOverrideNotesLengthRule rule = new CovenantOverrideNotesLengthRule(32);
        CovenantOverride item = CovenantOverrides.newCovenantOverride("x", "y");
        item.setNotes("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
