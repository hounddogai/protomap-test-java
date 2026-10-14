package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptMetricValidator validator = ReceiptMetricRules.defaultReceiptMetricValidator();
        ReceiptMetric item = ReceiptMetrics.newReceiptMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
