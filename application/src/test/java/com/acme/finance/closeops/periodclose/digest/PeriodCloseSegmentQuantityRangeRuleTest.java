package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseSegmentQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        PeriodCloseSegmentQuantityRangeRule rule = new PeriodCloseSegmentQuantityRangeRule(32, 86400);
        PeriodCloseSegment item = PeriodCloseSegments.newPeriodCloseSegment("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
