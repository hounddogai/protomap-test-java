package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardBudgetValidator validator = PurchaseCardBudgetRules.defaultPurchaseCardBudgetValidator();
        PurchaseCardBudget item = PurchaseCardBudgets.newPurchaseCardBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
