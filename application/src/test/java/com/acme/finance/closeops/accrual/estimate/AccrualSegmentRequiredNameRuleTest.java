package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualSegmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AccrualSegmentRequiredNameRule rule = new AccrualSegmentRequiredNameRule("accrual segment needs this field");
        AccrualSegment item = AccrualSegments.newAccrualSegment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
