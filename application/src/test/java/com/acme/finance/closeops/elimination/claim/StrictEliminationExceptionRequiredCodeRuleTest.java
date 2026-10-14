package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictEliminationExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictEliminationExceptionRequiredCodeRule rule = new StrictEliminationExceptionRequiredCodeRule("strict elimination exception needs this field");
        StrictEliminationException item = StrictEliminationExceptions.newStrictEliminationException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
