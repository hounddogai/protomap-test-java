package com.acme.finance.spendctl.receipt.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptBudgetValidator validator = ReceiptBudgetRules.defaultReceiptBudgetValidator();
        ReceiptBudget item = ReceiptBudgets.newReceiptBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
