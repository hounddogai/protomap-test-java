package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainGroupRequiredCodeRule rule = new ApprovalChainGroupRequiredCodeRule("approval chain group needs this field");
        ApprovalChainGroup item = ApprovalChainGroups.newApprovalChainGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
