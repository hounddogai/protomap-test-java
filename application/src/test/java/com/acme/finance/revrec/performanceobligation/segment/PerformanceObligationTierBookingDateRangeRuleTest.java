package com.acme.finance.revrec.performanceobligation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationTierBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        PerformanceObligationTierBookingDateRangeRule rule = new PerformanceObligationTierBookingDateRangeRule(3600, 86400);
        PerformanceObligationTier item = PerformanceObligationTiers.newPerformanceObligationTier("x", "y");
        item.setBookingDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
