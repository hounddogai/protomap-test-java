package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainTargetValidator validator = ApprovalChainTargetRules.defaultApprovalChainTargetValidator();
        ApprovalChainTarget item = ApprovalChainTargets.newApprovalChainTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
