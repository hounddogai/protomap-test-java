package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainAssignmentValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        BatchedApprovalChainAssignmentValueDateRangeRule rule = new BatchedApprovalChainAssignmentValueDateRangeRule(255, 3600);
        BatchedApprovalChainAssignment item = BatchedApprovalChainAssignments.newBatchedApprovalChainAssignment("x", "y");
        item.setValueDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
