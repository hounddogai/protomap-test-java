package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainThresholdApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        AdaptiveApprovalChainThresholdApprovalLimitRangeRule rule = new AdaptiveApprovalChainThresholdApprovalLimitRangeRule(6.1, 1511.6);
        AdaptiveApprovalChainThreshold item = AdaptiveApprovalChainThresholds.newAdaptiveApprovalChainThreshold("x", "y");
        item.setApprovalLimit(1513.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
