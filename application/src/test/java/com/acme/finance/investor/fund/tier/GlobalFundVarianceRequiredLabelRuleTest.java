package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFundVarianceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        GlobalFundVarianceRequiredLabelRule rule = new GlobalFundVarianceRequiredLabelRule("global fund variance needs this field");
        GlobalFundVariance item = GlobalFundVariances.newGlobalFundVariance("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
