package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationExceptionChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        TieredPerformanceObligationExceptionChannelLengthRule rule = new TieredPerformanceObligationExceptionChannelLengthRule(1000);
        TieredPerformanceObligationException item = TieredPerformanceObligationExceptions.newTieredPerformanceObligationException("x", "y");
        item.setChannel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
