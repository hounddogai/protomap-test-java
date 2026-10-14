package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionRecordRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        DistributionRecordRetriesRangeRule rule = new DistributionRecordRetriesRangeRule(80, 255);
        DistributionRecord item = DistributionRecords.newDistributionRecord("x", "y");
        item.setRetries(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
