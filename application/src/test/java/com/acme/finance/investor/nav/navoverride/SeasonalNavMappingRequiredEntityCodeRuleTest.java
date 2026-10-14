package com.acme.finance.investor.nav.navoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalNavMappingRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        SeasonalNavMappingRequiredEntityCodeRule rule = new SeasonalNavMappingRequiredEntityCodeRule("seasonal nav mapping needs a value");
        SeasonalNavMapping item = SeasonalNavMappings.newSeasonalNavMapping("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
