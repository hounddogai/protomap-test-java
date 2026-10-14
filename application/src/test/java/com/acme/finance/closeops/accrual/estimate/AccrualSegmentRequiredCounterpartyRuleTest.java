package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualSegmentRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        AccrualSegmentRequiredCounterpartyRule rule = new AccrualSegmentRequiredCounterpartyRule("accrual segment needs a value");
        AccrualSegment item = AccrualSegments.newAccrualSegment("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
