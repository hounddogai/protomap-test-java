package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallTargetCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        CapitalCallTargetCurrencyLengthRule rule = new CapitalCallTargetCurrencyLengthRule(80);
        CapitalCallTarget item = CapitalCallTargets.newCapitalCallTarget("x", "y");
        item.setCurrency("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
