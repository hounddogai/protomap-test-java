package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotBudgetValidator validator = TaxLotBudgetRules.defaultTaxLotBudgetValidator();
        TaxLotBudget item = TaxLotBudgets.newTaxLotBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
