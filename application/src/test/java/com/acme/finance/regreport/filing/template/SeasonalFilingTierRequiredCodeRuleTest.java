package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFilingTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalFilingTierRequiredCodeRule rule = new SeasonalFilingTierRequiredCodeRule("seasonal filing tier needs an entry");
        SeasonalFilingTier item = SeasonalFilingTiers.newSeasonalFilingTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
