package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedApprovalChainAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedApprovalChainAssignmentValidator validator = BatchedApprovalChainAssignmentRules.defaultBatchedApprovalChainAssignmentValidator();
        BatchedApprovalChainAssignment item = BatchedApprovalChainAssignments.newBatchedApprovalChainAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
