package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedFundPlanLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BatchedFundPlanLabelLengthRule rule = new BatchedFundPlanLabelLengthRule(120);
        BatchedFundPlan item = BatchedFundPlans.newBatchedFundPlan("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
