package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalNexusRequestReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        SeasonalNexusRequestReviewerLengthRule rule = new SeasonalNexusRequestReviewerLengthRule(80);
        SeasonalNexusRequest item = SeasonalNexusRequests.newSeasonalNexusRequest("x", "y");
        item.setReviewer("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
