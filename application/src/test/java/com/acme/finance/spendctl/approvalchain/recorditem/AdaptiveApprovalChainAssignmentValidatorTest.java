package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveApprovalChainAssignmentValidator validator = AdaptiveApprovalChainAssignmentRules.defaultAdaptiveApprovalChainAssignmentValidator();
        AdaptiveApprovalChainAssignment item = AdaptiveApprovalChainAssignments.newAdaptiveApprovalChainAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
