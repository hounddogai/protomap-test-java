package com.acme.finance.investor.nav.navoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalNavMappingTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SeasonalNavMappingTitleLengthRule rule = new SeasonalNavMappingTitleLengthRule(3600);
        SeasonalNavMapping item = SeasonalNavMappings.newSeasonalNavMapping("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
