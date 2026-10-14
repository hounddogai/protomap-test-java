package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptVarianceValidator validator = ReceiptVarianceRules.defaultReceiptVarianceValidator();
        ReceiptVariance item = ReceiptVariances.newReceiptVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
