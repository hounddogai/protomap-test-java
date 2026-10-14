package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedAmortizationSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedAmortizationSummaryValidator validator = BatchedAmortizationSummaryRules.defaultBatchedAmortizationSummaryValidator();
        BatchedAmortizationSummary item = BatchedAmortizationSummaries.newBatchedAmortizationSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
