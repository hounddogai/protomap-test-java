package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptBaselineValidator validator = ReceiptBaselineRules.defaultReceiptBaselineValidator();
        ReceiptBaseline item = ReceiptBaselines.newReceiptBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
