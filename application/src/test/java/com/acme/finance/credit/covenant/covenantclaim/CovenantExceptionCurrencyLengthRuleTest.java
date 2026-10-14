package com.acme.finance.credit.covenant.covenantclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantExceptionCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        CovenantExceptionCurrencyLengthRule rule = new CovenantExceptionCurrencyLengthRule(16);
        CovenantException item = CovenantExceptions.newCovenantException("x", "y");
        item.setCurrency("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
