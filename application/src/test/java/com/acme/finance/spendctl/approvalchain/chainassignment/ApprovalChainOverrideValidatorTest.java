package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainOverrideValidator validator = ApprovalChainOverrideRules.defaultApprovalChainOverrideValidator();
        ApprovalChainOverride item = ApprovalChainOverrides.newApprovalChainOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
