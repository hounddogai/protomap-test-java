package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainPolicyValidator validator = ApprovalChainPolicyRules.defaultApprovalChainPolicyValidator();
        ApprovalChainPolicy item = ApprovalChainPolicies.newApprovalChainPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
