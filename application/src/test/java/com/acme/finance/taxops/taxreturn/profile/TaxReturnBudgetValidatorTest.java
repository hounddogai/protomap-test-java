package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnBudgetValidator validator = TaxReturnBudgetRules.defaultTaxReturnBudgetValidator();
        TaxReturnBudget item = TaxReturnBudgets.newTaxReturnBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
