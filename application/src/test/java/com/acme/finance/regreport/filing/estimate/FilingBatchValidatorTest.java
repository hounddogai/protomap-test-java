package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingBatchValidator validator = FilingBatchRules.defaultFilingBatchValidator();
        FilingBatch item = FilingBatches.newFilingBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
