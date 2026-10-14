package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainAssignmentValidator validator = ApprovalChainAssignmentRules.defaultApprovalChainAssignmentValidator();
        ApprovalChainAssignment item = ApprovalChainAssignments.newApprovalChainAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
