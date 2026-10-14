package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainAssignmentLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        BatchedApprovalChainAssignmentLedgerCodeLengthRule rule = new BatchedApprovalChainAssignmentLedgerCodeLengthRule(255);
        BatchedApprovalChainAssignment item = BatchedApprovalChainAssignments.newBatchedApprovalChainAssignment("x", "y");
        item.setLedgerCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
