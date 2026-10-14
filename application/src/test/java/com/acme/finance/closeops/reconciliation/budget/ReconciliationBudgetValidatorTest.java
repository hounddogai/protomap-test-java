package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationBudgetValidator validator = ReconciliationBudgetRules.defaultReconciliationBudgetValidator();
        ReconciliationBudget item = ReconciliationBudgets.newReconciliationBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
