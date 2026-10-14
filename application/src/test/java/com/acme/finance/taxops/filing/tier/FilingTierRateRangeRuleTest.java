package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingTierRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        FilingTierRateRangeRule rule = new FilingTierRateRangeRule(5.6, 3335.3);
        FilingTier item = FilingTiers.newFilingTier("x", "y");
        item.setRate(3336.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
