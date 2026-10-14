package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCapitalCallOverrideWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        PendingCapitalCallOverrideWeightRangeRule rule = new PendingCapitalCallOverrideWeightRangeRule(7.7, 4375.6);
        PendingCapitalCallOverride item = PendingCapitalCallOverrides.newPendingCapitalCallOverride("x", "y");
        item.setWeight(4377.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
