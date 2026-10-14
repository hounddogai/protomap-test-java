package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PeriodCloseBundleRequiredCodeRule rule = new PeriodCloseBundleRequiredCodeRule("period close bundle needs an entry");
        PeriodCloseBundle item = PeriodCloseBundles.newPeriodCloseBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
