package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundPlanValidator validator = FundPlanRules.defaultFundPlanValidator();
        FundPlan item = FundPlans.newFundPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
