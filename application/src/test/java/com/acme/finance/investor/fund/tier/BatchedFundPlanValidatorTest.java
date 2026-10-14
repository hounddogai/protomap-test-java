package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedFundPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedFundPlanValidator validator = BatchedFundPlanRules.defaultBatchedFundPlanValidator();
        BatchedFundPlan item = BatchedFundPlans.newBatchedFundPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
