package com.acme.finance.taxops.taxlot.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxLotSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingTaxLotSegmentCodeLengthRule rule = new PendingTaxLotSegmentCodeLengthRule(16);
        PendingTaxLotSegment item = PendingTaxLotSegments.newPendingTaxLotSegment("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
