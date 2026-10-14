package com.acme.finance.credit.rating.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRatingRequestRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        PendingRatingRequestRegionLengthRule rule = new PendingRatingRequestRegionLengthRule(32);
        PendingRatingRequest item = PendingRatingRequests.newPendingRatingRequest("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
