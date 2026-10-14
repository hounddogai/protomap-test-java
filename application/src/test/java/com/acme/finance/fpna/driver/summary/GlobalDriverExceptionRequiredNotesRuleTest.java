package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDriverExceptionRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        GlobalDriverExceptionRequiredNotesRule rule = new GlobalDriverExceptionRequiredNotesRule("global driver exception needs this field");
        GlobalDriverException item = GlobalDriverExceptions.newGlobalDriverException("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
