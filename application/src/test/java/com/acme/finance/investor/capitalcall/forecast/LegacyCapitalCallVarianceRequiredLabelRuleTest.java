package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCapitalCallVarianceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LegacyCapitalCallVarianceRequiredLabelRule rule = new LegacyCapitalCallVarianceRequiredLabelRule("legacy capital call variance needs this field");
        LegacyCapitalCallVariance item = LegacyCapitalCallVariances.newLegacyCapitalCallVariance("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
