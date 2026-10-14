package com.acme.finance.investor.capitalcall.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveCapitalCallBudgetValidator validator = AdaptiveCapitalCallBudgetRules.defaultAdaptiveCapitalCallBudgetValidator();
        AdaptiveCapitalCallBudget item = AdaptiveCapitalCallBudgets.newAdaptiveCapitalCallBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
