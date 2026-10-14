package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantRollupCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        CovenantRollupCurrencyLengthRule rule = new CovenantRollupCurrencyLengthRule(32);
        CovenantRollup item = CovenantRollups.newCovenantRollup("x", "y");
        item.setCurrency("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
