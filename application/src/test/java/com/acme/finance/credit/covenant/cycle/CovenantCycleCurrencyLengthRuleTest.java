package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantCycleCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        CovenantCycleCurrencyLengthRule rule = new CovenantCycleCurrencyLengthRule(32);
        CovenantCycle item = CovenantCycles.newCovenantCycle("x", "y");
        item.setCurrency("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
