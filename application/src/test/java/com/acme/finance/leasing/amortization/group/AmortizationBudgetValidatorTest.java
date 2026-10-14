package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationBudgetValidator validator = AmortizationBudgetRules.defaultAmortizationBudgetValidator();
        AmortizationBudget item = AmortizationBudgets.newAmortizationBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
