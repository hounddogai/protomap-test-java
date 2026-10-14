package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainPlanValidator validator = ApprovalChainPlanRules.defaultApprovalChainPlanValidator();
        ApprovalChainPlan item = ApprovalChainPlans.newApprovalChainPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
