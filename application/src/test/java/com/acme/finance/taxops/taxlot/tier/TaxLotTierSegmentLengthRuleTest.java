package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotTierSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        TaxLotTierSegmentLengthRule rule = new TaxLotTierSegmentLengthRule(3600);
        TaxLotTier item = TaxLotTiers.newTaxLotTier("x", "y");
        item.setSegment("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
