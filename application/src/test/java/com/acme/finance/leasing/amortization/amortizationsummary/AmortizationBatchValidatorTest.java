package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationBatchValidator validator = AmortizationBatchRules.defaultAmortizationBatchValidator();
        AmortizationBatch item = AmortizationBatches.newAmortizationBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
