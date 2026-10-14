package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainThresholdBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        AdaptiveApprovalChainThresholdBudgetRangeRule rule = new AdaptiveApprovalChainThresholdBudgetRangeRule(6.5, 778.9);
        AdaptiveApprovalChainThreshold item = AdaptiveApprovalChainThresholds.newAdaptiveApprovalChainThreshold("x", "y");
        item.setBudget(780.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
