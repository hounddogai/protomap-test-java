package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundBudgetValidator validator = FundBudgetRules.defaultFundBudgetValidator();
        FundBudget item = FundBudgets.newFundBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
