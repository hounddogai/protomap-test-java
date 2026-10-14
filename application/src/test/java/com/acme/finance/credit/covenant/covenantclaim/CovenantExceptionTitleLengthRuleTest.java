package com.acme.finance.credit.covenant.covenantclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantExceptionTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CovenantExceptionTitleLengthRule rule = new CovenantExceptionTitleLengthRule(86400);
        CovenantException item = CovenantExceptions.newCovenantException("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
