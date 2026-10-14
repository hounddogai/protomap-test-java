package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCapitalCallVarianceUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        LegacyCapitalCallVarianceUnitLengthRule rule = new LegacyCapitalCallVarianceUnitLengthRule(120);
        LegacyCapitalCallVariance item = LegacyCapitalCallVariances.newLegacyCapitalCallVariance("x", "y");
        item.setUnit("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
