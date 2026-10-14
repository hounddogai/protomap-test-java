package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseBundleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PeriodCloseBundleRequiredLabelRule rule = new PeriodCloseBundleRequiredLabelRule("period close bundle needs this field");
        PeriodCloseBundle item = PeriodCloseBundles.newPeriodCloseBundle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
