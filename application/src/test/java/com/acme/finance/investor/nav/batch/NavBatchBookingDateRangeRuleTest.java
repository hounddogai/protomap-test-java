package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavBatchBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        NavBatchBookingDateRangeRule rule = new NavBatchBookingDateRangeRule(1000, 1000);
        NavBatch item = NavBatches.newNavBatch("x", "y");
        item.setBookingDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
