package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainMetricRequiredCodeRule rule = new ApprovalChainMetricRequiredCodeRule("approval chain metric needs an entry");
        ApprovalChainMetric item = ApprovalChainMetrics.newApprovalChainMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
