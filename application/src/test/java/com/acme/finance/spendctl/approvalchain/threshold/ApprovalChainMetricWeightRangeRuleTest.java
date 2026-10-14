package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainMetricWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        ApprovalChainMetricWeightRangeRule rule = new ApprovalChainMetricWeightRangeRule(8.0, 4776.2);
        ApprovalChainMetric item = ApprovalChainMetrics.newApprovalChainMetric("x", "y");
        item.setWeight(4777.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
