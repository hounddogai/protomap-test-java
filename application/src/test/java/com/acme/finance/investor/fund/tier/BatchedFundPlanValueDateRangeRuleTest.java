package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedFundPlanValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        BatchedFundPlanValueDateRangeRule rule = new BatchedFundPlanValueDateRangeRule(64, 255);
        BatchedFundPlan item = BatchedFundPlans.newBatchedFundPlan("x", "y");
        item.setValueDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
