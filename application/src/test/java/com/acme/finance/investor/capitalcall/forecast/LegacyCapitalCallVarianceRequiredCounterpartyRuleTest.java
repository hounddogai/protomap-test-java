package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCapitalCallVarianceRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        LegacyCapitalCallVarianceRequiredCounterpartyRule rule = new LegacyCapitalCallVarianceRequiredCounterpartyRule("legacy capital call variance needs a value");
        LegacyCapitalCallVariance item = LegacyCapitalCallVariances.newLegacyCapitalCallVariance("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
