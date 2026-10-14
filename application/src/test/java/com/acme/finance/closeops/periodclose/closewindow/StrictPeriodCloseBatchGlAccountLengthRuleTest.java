package com.acme.finance.closeops.periodclose.closewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPeriodCloseBatchGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        StrictPeriodCloseBatchGlAccountLengthRule rule = new StrictPeriodCloseBatchGlAccountLengthRule(255);
        StrictPeriodCloseBatch item = StrictPeriodCloseBatches.newStrictPeriodCloseBatch("x", "y");
        item.setGlAccount("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
