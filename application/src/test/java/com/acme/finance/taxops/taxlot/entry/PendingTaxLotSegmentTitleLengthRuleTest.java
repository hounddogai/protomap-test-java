package com.acme.finance.taxops.taxlot.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxLotSegmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PendingTaxLotSegmentTitleLengthRule rule = new PendingTaxLotSegmentTitleLengthRule(16);
        PendingTaxLotSegment item = PendingTaxLotSegments.newPendingTaxLotSegment("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
