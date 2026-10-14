package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackEliminationExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackEliminationExceptionRequiredCodeRule rule = new FallbackEliminationExceptionRequiredCodeRule("fallback elimination exception needs this field");
        FallbackEliminationException item = FallbackEliminationExceptions.newFallbackEliminationException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
