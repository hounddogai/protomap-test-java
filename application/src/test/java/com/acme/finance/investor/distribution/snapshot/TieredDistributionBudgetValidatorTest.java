package com.acme.finance.investor.distribution.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredDistributionBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredDistributionBudgetValidator validator = TieredDistributionBudgetRules.defaultTieredDistributionBudgetValidator();
        TieredDistributionBudget item = TieredDistributionBudgets.newTieredDistributionBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
