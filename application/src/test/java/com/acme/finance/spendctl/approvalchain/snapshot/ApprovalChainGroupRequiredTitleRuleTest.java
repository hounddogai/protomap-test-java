package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainGroupRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ApprovalChainGroupRequiredTitleRule rule = new ApprovalChainGroupRequiredTitleRule("approval chain group needs an entry");
        ApprovalChainGroup item = ApprovalChainGroups.newApprovalChainGroup("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
