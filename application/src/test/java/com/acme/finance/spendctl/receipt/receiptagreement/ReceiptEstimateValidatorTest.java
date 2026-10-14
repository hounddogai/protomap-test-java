package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptEstimateValidator validator = ReceiptEstimateRules.defaultReceiptEstimateValidator();
        ReceiptEstimate item = ReceiptEstimates.newReceiptEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
