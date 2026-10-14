package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainMetricSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        ApprovalChainMetricSummaryLengthRule rule = new ApprovalChainMetricSummaryLengthRule(3600);
        ApprovalChainMetric item = ApprovalChainMetrics.newApprovalChainMetric("x", "y");
        item.setSummary("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
