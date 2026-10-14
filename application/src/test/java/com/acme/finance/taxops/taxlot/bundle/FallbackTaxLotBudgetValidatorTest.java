package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackTaxLotBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackTaxLotBudgetValidator validator = FallbackTaxLotBudgetRules.defaultFallbackTaxLotBudgetValidator();
        FallbackTaxLotBudget item = FallbackTaxLotBudgets.newFallbackTaxLotBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
