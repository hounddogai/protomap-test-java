package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCapitalCallVarianceRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        LegacyCapitalCallVarianceRequiredUnitRule rule = new LegacyCapitalCallVarianceRequiredUnitRule("legacy capital call variance needs a value");
        LegacyCapitalCallVariance item = LegacyCapitalCallVariances.newLegacyCapitalCallVariance("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
