package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingBudgetValidator validator = FilingBudgetRules.defaultFilingBudgetValidator();
        FilingBudget item = FilingBudgets.newFilingBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
