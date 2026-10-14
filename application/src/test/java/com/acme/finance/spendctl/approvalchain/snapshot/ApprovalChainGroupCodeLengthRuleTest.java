package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainGroupCodeLengthRule rule = new ApprovalChainGroupCodeLengthRule(3600);
        ApprovalChainGroup item = ApprovalChainGroups.newApprovalChainGroup("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
