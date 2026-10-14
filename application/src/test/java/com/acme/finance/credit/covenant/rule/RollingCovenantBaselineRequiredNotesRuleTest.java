package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingCovenantBaselineRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        RollingCovenantBaselineRequiredNotesRule rule = new RollingCovenantBaselineRequiredNotesRule("rolling covenant baseline needs this field");
        RollingCovenantBaseline item = RollingCovenantBaselines.newRollingCovenantBaseline("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
