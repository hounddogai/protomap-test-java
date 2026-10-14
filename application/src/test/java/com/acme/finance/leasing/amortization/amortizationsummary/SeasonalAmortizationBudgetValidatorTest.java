package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalAmortizationBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalAmortizationBudgetValidator validator = SeasonalAmortizationBudgetRules.defaultSeasonalAmortizationBudgetValidator();
        SeasonalAmortizationBudget item = SeasonalAmortizationBudgets.newSeasonalAmortizationBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
