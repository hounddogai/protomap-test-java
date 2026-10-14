package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryApprovalChainAssignmentUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        PrimaryApprovalChainAssignmentUnitLengthRule rule = new PrimaryApprovalChainAssignmentUnitLengthRule(255);
        PrimaryApprovalChainAssignment item = PrimaryApprovalChainAssignments.newPrimaryApprovalChainAssignment("x", "y");
        item.setUnit("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
