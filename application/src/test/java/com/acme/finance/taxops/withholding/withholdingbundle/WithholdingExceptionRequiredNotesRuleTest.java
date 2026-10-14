package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingExceptionRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        WithholdingExceptionRequiredNotesRule rule = new WithholdingExceptionRequiredNotesRule("withholding exception needs this field");
        WithholdingException item = WithholdingExceptions.newWithholdingException("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
