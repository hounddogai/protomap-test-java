package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainEstimateEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        ApprovalChainEstimateEntityCodeLengthRule rule = new ApprovalChainEstimateEntityCodeLengthRule(3600);
        ApprovalChainEstimate item = ApprovalChainEstimates.newApprovalChainEstimate("x", "y");
        item.setEntityCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
