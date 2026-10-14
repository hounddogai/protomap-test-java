package com.acme.finance.taxops.taxlot.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxLotSegmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PendingTaxLotSegmentRequiredNameRule rule = new PendingTaxLotSegmentRequiredNameRule("pending tax lot segment needs this field");
        PendingTaxLotSegment item = PendingTaxLotSegments.newPendingTaxLotSegment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
