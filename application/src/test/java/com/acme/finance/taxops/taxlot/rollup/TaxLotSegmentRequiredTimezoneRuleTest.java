package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotSegmentRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        TaxLotSegmentRequiredTimezoneRule rule = new TaxLotSegmentRequiredTimezoneRule("tax lot segment needs this field");
        TaxLotSegment item = TaxLotSegments.newTaxLotSegment("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
