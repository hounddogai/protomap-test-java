package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainTemplateRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        ApprovalChainTemplateRatioRangeRule rule = new ApprovalChainTemplateRatioRangeRule(1.8, 3555.8);
        ApprovalChainTemplate item = ApprovalChainTemplates.newApprovalChainTemplate("x", "y");
        item.setRatio(3557.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
