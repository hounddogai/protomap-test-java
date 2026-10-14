package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedFundPlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedFundPlanCodeLengthRule rule = new BatchedFundPlanCodeLengthRule(80);
        BatchedFundPlan item = BatchedFundPlans.newBatchedFundPlan("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
