package com.acme.finance.credit.covenant.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantOverrideRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        CovenantOverrideRequiredNotesRule rule = new CovenantOverrideRequiredNotesRule("covenant override needs this field");
        CovenantOverride item = CovenantOverrides.newCovenantOverride("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
