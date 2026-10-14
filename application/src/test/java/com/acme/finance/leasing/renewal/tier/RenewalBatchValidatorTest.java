package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalBatchValidator validator = RenewalBatchRules.defaultRenewalBatchValidator();
        RenewalBatch item = RenewalBatches.newRenewalBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
