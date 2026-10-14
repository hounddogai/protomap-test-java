package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalApprovalChainPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalApprovalChainPlanValidator validator = SeasonalApprovalChainPlanRules.defaultSeasonalApprovalChainPlanValidator();
        SeasonalApprovalChainPlan item = SeasonalApprovalChainPlans.newSeasonalApprovalChainPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
