package com.acme.finance.closeops.elimination.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationExceptionNameLengthRuleTest {
    @Test
    void flagsALongName() {
        EliminationExceptionNameLengthRule rule = new EliminationExceptionNameLengthRule(86400);
        EliminationException item = EliminationExceptions.newEliminationException("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
