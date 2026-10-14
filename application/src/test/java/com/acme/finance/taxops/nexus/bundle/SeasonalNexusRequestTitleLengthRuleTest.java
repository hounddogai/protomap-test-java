package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalNexusRequestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SeasonalNexusRequestTitleLengthRule rule = new SeasonalNexusRequestTitleLengthRule(86400);
        SeasonalNexusRequest item = SeasonalNexusRequests.newSeasonalNexusRequest("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
