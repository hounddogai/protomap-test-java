package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCapitalCallVarianceCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        LegacyCapitalCallVarianceCounterpartyLengthRule rule = new LegacyCapitalCallVarianceCounterpartyLengthRule(32);
        LegacyCapitalCallVariance item = LegacyCapitalCallVariances.newLegacyCapitalCallVariance("x", "y");
        item.setCounterparty("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
