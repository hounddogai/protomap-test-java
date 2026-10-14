package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavSegmentFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        NavSegmentFiscalPeriodLengthRule rule = new NavSegmentFiscalPeriodLengthRule(64);
        NavSegment item = NavSegments.newNavSegment("x", "y");
        item.setFiscalPeriod("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
