package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualSegmentChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        AccrualSegmentChecksumLengthRule rule = new AccrualSegmentChecksumLengthRule(64);
        AccrualSegment item = AccrualSegments.newAccrualSegment("x", "y");
        item.setChecksum("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
