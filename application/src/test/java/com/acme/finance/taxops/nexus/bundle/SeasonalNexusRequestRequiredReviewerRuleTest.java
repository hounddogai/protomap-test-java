package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalNexusRequestRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        SeasonalNexusRequestRequiredReviewerRule rule = new SeasonalNexusRequestRequiredReviewerRule("seasonal nexus request needs an entry");
        SeasonalNexusRequest item = SeasonalNexusRequests.newSeasonalNexusRequest("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
