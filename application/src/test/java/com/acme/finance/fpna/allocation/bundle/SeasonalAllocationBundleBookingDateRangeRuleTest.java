package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAllocationBundleBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        SeasonalAllocationBundleBookingDateRangeRule rule = new SeasonalAllocationBundleBookingDateRangeRule(1000, 86400);
        SeasonalAllocationBundle item = SeasonalAllocationBundles.newSeasonalAllocationBundle("x", "y");
        item.setBookingDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
