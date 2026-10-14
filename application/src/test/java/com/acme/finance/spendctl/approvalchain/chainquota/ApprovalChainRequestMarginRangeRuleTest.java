package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainRequestMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ApprovalChainRequestMarginRangeRule rule = new ApprovalChainRequestMarginRangeRule(3.6, 724.1);
        ApprovalChainRequest item = ApprovalChainRequests.newApprovalChainRequest("x", "y");
        item.setMargin(725.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
