package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionEntryAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        DistributionEntryAttemptsRangeRule rule = new DistributionEntryAttemptsRangeRule(16, 3600);
        DistributionEntry item = DistributionEntries.newDistributionEntry("x", "y");
        item.setAttempts(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
