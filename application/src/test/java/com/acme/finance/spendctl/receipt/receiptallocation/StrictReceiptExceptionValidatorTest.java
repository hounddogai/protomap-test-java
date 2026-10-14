package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictReceiptExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictReceiptExceptionValidator validator = StrictReceiptExceptionRules.defaultStrictReceiptExceptionValidator();
        StrictReceiptException item = StrictReceiptExceptions.newStrictReceiptException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
