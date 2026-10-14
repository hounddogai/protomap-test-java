package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRequestDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ScheduledPlanVersionRequestDiscountRangeRule rule = new ScheduledPlanVersionRequestDiscountRangeRule(4.4, 788.0);
        ScheduledPlanVersionRequest item = ScheduledPlanVersionRequests.newScheduledPlanVersionRequest("x", "y");
        item.setDiscount(789.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
