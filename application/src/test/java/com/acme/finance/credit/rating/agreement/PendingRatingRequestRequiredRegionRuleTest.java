package com.acme.finance.credit.rating.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRatingRequestRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PendingRatingRequestRequiredRegionRule rule = new PendingRatingRequestRequiredRegionRule("pending rating request needs this field");
        PendingRatingRequest item = PendingRatingRequests.newPendingRatingRequest("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
