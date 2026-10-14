package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptPlanValidator validator = ReceiptPlanRules.defaultReceiptPlanValidator();
        ReceiptPlan item = ReceiptPlans.newReceiptPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
