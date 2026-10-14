package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryApprovalChainAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryApprovalChainAssignmentCodeLengthRule rule = new PrimaryApprovalChainAssignmentCodeLengthRule(86400);
        PrimaryApprovalChainAssignment item = PrimaryApprovalChainAssignments.newPrimaryApprovalChainAssignment("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
