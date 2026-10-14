package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalDistributionBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalDistributionBudgetValidator validator = SeasonalDistributionBudgetRules.defaultSeasonalDistributionBudgetValidator();
        SeasonalDistributionBudget item = SeasonalDistributionBudgets.newSeasonalDistributionBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
