package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryApprovalChainAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryApprovalChainAssignmentRequiredCodeRule rule = new PrimaryApprovalChainAssignmentRequiredCodeRule("primary approval chain assignment needs an entry");
        PrimaryApprovalChainAssignment item = PrimaryApprovalChainAssignments.newPrimaryApprovalChainAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
