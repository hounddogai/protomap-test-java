package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainMetricCodeLengthRule rule = new ApprovalChainMetricCodeLengthRule(255);
        ApprovalChainMetric item = ApprovalChainMetrics.newApprovalChainMetric("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
