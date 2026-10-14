package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryApprovalChainAssignmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PrimaryApprovalChainAssignmentRequiredLabelRule rule = new PrimaryApprovalChainAssignmentRequiredLabelRule("primary approval chain assignment needs an entry");
        PrimaryApprovalChainAssignment item = PrimaryApprovalChainAssignments.newPrimaryApprovalChainAssignment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
