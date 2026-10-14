package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalNexusRequestMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        SeasonalNexusRequestMarginRangeRule rule = new SeasonalNexusRequestMarginRangeRule(7.0, 4545.4);
        SeasonalNexusRequest item = SeasonalNexusRequests.newSeasonalNexusRequest("x", "y");
        item.setMargin(4546.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
