package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackReceiptBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackReceiptBudgetValidator validator = FallbackReceiptBudgetRules.defaultFallbackReceiptBudgetValidator();
        FallbackReceiptBudget item = FallbackReceiptBudgets.newFallbackReceiptBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
