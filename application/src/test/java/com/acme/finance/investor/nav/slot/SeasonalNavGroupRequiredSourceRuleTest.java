package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalNavGroupRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        SeasonalNavGroupRequiredSourceRule rule = new SeasonalNavGroupRequiredSourceRule("seasonal nav group needs a value");
        SeasonalNavGroup item = SeasonalNavGroups.newSeasonalNavGroup("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
