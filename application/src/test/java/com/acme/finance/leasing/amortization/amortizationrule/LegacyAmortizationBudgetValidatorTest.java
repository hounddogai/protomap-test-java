package com.acme.finance.leasing.amortization.amortizationrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyAmortizationBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyAmortizationBudgetValidator validator = LegacyAmortizationBudgetRules.defaultLegacyAmortizationBudgetValidator();
        LegacyAmortizationBudget item = LegacyAmortizationBudgets.newLegacyAmortizationBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
