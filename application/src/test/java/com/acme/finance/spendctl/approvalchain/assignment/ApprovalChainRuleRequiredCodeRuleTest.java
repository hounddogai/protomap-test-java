package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainRuleRequiredCodeRule rule = new ApprovalChainRuleRequiredCodeRule("approval chain rule needs an entry");
        ApprovalChainRule item = ApprovalChainRules.newApprovalChainRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
