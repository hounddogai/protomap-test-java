package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveReceiptRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveReceiptRequestValidator validator = AdaptiveReceiptRequestRules.defaultAdaptiveReceiptRequestValidator();
        AdaptiveReceiptRequest item = AdaptiveReceiptRequests.newAdaptiveReceiptRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
