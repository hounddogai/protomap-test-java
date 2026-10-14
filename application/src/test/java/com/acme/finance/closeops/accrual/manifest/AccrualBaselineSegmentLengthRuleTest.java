package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualBaselineSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        AccrualBaselineSegmentLengthRule rule = new AccrualBaselineSegmentLengthRule(86400);
        AccrualBaseline item = AccrualBaselines.newAccrualBaseline("x", "y");
        item.setSegment("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
