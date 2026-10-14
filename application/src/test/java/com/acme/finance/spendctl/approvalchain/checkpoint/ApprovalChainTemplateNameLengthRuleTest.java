package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainTemplateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ApprovalChainTemplateNameLengthRule rule = new ApprovalChainTemplateNameLengthRule(120);
        ApprovalChainTemplate item = ApprovalChainTemplates.newApprovalChainTemplate("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
