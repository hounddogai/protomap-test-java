package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainEstimateCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        ApprovalChainEstimateCostRangeRule rule = new ApprovalChainEstimateCostRangeRule(3.1, 676.3);
        ApprovalChainEstimate item = ApprovalChainEstimates.newApprovalChainEstimate("x", "y");
        item.setCost(677.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
