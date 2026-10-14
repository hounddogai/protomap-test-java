package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingTierInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        FilingTierInterestRateRangeRule rule = new FilingTierInterestRateRangeRule(3.3, 1902.3);
        FilingTier item = FilingTiers.newFilingTier("x", "y");
        item.setInterestRate(1903.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
