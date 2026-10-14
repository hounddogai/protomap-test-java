package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedFundPlanRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedFundPlanRequiredCodeRule rule = new BatchedFundPlanRequiredCodeRule("batched fund plan needs an entry");
        BatchedFundPlan item = BatchedFundPlans.newBatchedFundPlan("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
