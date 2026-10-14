package com.acme.finance.spendctl.approvalchain.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainQuotaRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        ApprovalChainQuotaRatioRangeRule rule = new ApprovalChainQuotaRatioRangeRule(0.1, 3667.1);
        ApprovalChainQuota item = ApprovalChainQuotas.newApprovalChainQuota("x", "y");
        item.setRatio(3668.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
