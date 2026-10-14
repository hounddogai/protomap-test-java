package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingTierScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        FilingTierScoreRangeRule rule = new FilingTierScoreRangeRule(8.0, 2633.5);
        FilingTier item = FilingTiers.newFilingTier("x", "y");
        item.setScore(2635.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
