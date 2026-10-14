package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalFilingTierPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        SeasonalFilingTierPhoneLengthRule rule = new SeasonalFilingTierPhoneLengthRule(255);
        SeasonalFilingTier item = SeasonalFilingTiers.newSeasonalFilingTier("x", "y");
        item.setPhone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
