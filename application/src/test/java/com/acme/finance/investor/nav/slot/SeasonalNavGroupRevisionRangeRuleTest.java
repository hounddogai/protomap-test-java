package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalNavGroupRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        SeasonalNavGroupRevisionRangeRule rule = new SeasonalNavGroupRevisionRangeRule(80, 3600);
        SeasonalNavGroup item = SeasonalNavGroups.newSeasonalNavGroup("x", "y");
        item.setRevision(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
