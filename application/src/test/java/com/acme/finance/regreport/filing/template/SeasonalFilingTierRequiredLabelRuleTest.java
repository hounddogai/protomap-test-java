package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFilingTierRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SeasonalFilingTierRequiredLabelRule rule = new SeasonalFilingTierRequiredLabelRule("seasonal filing tier needs this field");
        SeasonalFilingTier item = SeasonalFilingTiers.newSeasonalFilingTier("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
