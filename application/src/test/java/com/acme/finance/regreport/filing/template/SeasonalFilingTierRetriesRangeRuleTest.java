package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalFilingTierRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        SeasonalFilingTierRetriesRangeRule rule = new SeasonalFilingTierRetriesRangeRule(80, 86400);
        SeasonalFilingTier item = SeasonalFilingTiers.newSeasonalFilingTier("x", "y");
        item.setRetries(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
