package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotSegmentTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        TaxLotSegmentTimezoneLengthRule rule = new TaxLotSegmentTimezoneLengthRule(16);
        TaxLotSegment item = TaxLotSegments.newTaxLotSegment("x", "y");
        item.setTimezone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
