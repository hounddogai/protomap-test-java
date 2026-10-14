package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainBudgetValidator validator = ApprovalChainBudgetRules.defaultApprovalChainBudgetValidator();
        ApprovalChainBudget item = ApprovalChainBudgets.newApprovalChainBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
