package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainRequestMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        ApprovalChainRequestMaximumRangeRule rule = new ApprovalChainRequestMaximumRangeRule(5.7, 1718.9);
        ApprovalChainRequest item = ApprovalChainRequests.newApprovalChainRequest("x", "y");
        item.setMaximum(1720.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
