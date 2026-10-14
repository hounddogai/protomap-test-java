package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalNavGroupLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        SeasonalNavGroupLimitRangeRule rule = new SeasonalNavGroupLimitRangeRule(64, 80);
        SeasonalNavGroup item = SeasonalNavGroups.newSeasonalNavGroup("x", "y");
        item.setLimit(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
