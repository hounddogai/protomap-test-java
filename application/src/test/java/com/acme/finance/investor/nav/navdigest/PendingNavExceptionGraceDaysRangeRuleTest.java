package com.acme.finance.investor.nav.navdigest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingNavExceptionGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        PendingNavExceptionGraceDaysRangeRule rule = new PendingNavExceptionGraceDaysRangeRule(16, 255);
        PendingNavException item = PendingNavExceptions.newPendingNavException("x", "y");
        item.setGraceDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
