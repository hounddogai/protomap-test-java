package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainAssignmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ApprovalChainAssignmentRequiredTitleRule rule = new ApprovalChainAssignmentRequiredTitleRule("approval chain assignment needs an entry");
        ApprovalChainAssignment item = ApprovalChainAssignments.newApprovalChainAssignment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
