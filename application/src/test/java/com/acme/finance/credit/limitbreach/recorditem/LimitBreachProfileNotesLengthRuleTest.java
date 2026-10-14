package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachProfileNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        LimitBreachProfileNotesLengthRule rule = new LimitBreachProfileNotesLengthRule(80);
        LimitBreachProfile item = LimitBreachProfiles.newLimitBreachProfile("x", "y");
        item.setNotes("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
