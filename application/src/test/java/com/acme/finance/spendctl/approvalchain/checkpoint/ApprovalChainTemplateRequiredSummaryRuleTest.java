package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainTemplateRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        ApprovalChainTemplateRequiredSummaryRule rule = new ApprovalChainTemplateRequiredSummaryRule("approval chain template needs a value");
        ApprovalChainTemplate item = ApprovalChainTemplates.newApprovalChainTemplate("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
