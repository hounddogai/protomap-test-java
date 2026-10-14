package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseBundleExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        PeriodCloseBundleExternalRefLengthRule rule = new PeriodCloseBundleExternalRefLengthRule(64);
        PeriodCloseBundle item = PeriodCloseBundles.newPeriodCloseBundle("x", "y");
        item.setExternalRef("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
