package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseBundleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PeriodCloseBundleLabelLengthRule rule = new PeriodCloseBundleLabelLengthRule(32);
        PeriodCloseBundle item = PeriodCloseBundles.newPeriodCloseBundle("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
