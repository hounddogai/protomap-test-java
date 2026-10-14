package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionRecordDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        DistributionRecordDiscountRangeRule rule = new DistributionRecordDiscountRangeRule(2.6, 4726.5);
        DistributionRecord item = DistributionRecords.newDistributionRecord("x", "y");
        item.setDiscount(4728.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
