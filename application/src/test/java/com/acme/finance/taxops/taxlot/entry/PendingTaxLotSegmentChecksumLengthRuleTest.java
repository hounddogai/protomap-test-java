package com.acme.finance.taxops.taxlot.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxLotSegmentChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        PendingTaxLotSegmentChecksumLengthRule rule = new PendingTaxLotSegmentChecksumLengthRule(86400);
        PendingTaxLotSegment item = PendingTaxLotSegments.newPendingTaxLotSegment("x", "y");
        item.setChecksum("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
