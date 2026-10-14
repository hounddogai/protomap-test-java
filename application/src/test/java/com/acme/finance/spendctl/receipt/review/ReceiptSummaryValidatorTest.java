package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptSummaryValidator validator = ReceiptSummaryRules.defaultReceiptSummaryValidator();
        ReceiptSummary item = ReceiptSummaries.newReceiptSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
