package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundEntryBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        FundEntryBatchSizeRangeRule rule = new FundEntryBatchSizeRangeRule(32, 86400);
        FundEntry item = FundEntries.newFundEntry("x", "y");
        item.setBatchSize(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
