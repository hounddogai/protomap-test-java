package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallBatchInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        CapitalCallBatchInterestRateRangeRule rule = new CapitalCallBatchInterestRateRangeRule(3.7, 1834.2);
        CapitalCallBatch item = CapitalCallBatches.newCapitalCallBatch("x", "y");
        item.setInterestRate(1835.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
