package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFilingTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalFilingTierCodeLengthRule rule = new SeasonalFilingTierCodeLengthRule(120);
        SeasonalFilingTier item = SeasonalFilingTiers.newSeasonalFilingTier("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
