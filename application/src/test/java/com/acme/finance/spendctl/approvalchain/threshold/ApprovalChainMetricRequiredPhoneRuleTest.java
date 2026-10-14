package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainMetricRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        ApprovalChainMetricRequiredPhoneRule rule = new ApprovalChainMetricRequiredPhoneRule("approval chain metric needs this field");
        ApprovalChainMetric item = ApprovalChainMetrics.newApprovalChainMetric("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
