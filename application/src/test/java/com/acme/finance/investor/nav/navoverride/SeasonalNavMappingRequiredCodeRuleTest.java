package com.acme.finance.investor.nav.navoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalNavMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalNavMappingRequiredCodeRule rule = new SeasonalNavMappingRequiredCodeRule("seasonal nav mapping needs a value");
        SeasonalNavMapping item = SeasonalNavMappings.newSeasonalNavMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
