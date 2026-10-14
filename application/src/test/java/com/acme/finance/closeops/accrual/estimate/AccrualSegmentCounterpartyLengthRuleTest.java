package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualSegmentCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        AccrualSegmentCounterpartyLengthRule rule = new AccrualSegmentCounterpartyLengthRule(80);
        AccrualSegment item = AccrualSegments.newAccrualSegment("x", "y");
        item.setCounterparty("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
