package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingCovenantBaselineNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        RollingCovenantBaselineNotesLengthRule rule = new RollingCovenantBaselineNotesLengthRule(64);
        RollingCovenantBaseline item = RollingCovenantBaselines.newRollingCovenantBaseline("x", "y");
        item.setNotes("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
