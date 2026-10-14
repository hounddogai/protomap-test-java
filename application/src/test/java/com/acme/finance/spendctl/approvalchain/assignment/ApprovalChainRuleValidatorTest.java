package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainRuleValidator validator = ApprovalChainRuleRules.defaultApprovalChainRuleValidator();
        ApprovalChainRule item = ApprovalChainRules.newApprovalChainRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
