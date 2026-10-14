package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionEntryTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DistributionEntryTitleLengthRule rule = new DistributionEntryTitleLengthRule(1000);
        DistributionEntry item = DistributionEntries.newDistributionEntry("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
