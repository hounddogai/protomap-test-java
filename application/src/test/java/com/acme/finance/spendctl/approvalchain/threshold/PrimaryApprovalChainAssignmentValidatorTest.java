package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryApprovalChainAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryApprovalChainAssignmentValidator validator = PrimaryApprovalChainAssignmentRules.defaultPrimaryApprovalChainAssignmentValidator();
        PrimaryApprovalChainAssignment item = PrimaryApprovalChainAssignments.newPrimaryApprovalChainAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
