package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseSegmentCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        PeriodCloseSegmentCurrencyLengthRule rule = new PeriodCloseSegmentCurrencyLengthRule(80);
        PeriodCloseSegment item = PeriodCloseSegments.newPeriodCloseSegment("x", "y");
        item.setCurrency("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
