package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingSegmentGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        BillingSegmentGraceDaysRangeRule rule = new BillingSegmentGraceDaysRangeRule(3600, 86400);
        BillingSegment item = BillingSegments.newBillingSegment("x", "y");
        item.setGraceDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
