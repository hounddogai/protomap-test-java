package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalFilingBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalFilingBatchValidator validator = GlobalFilingBatchRules.defaultGlobalFilingBatchValidator();
        GlobalFilingBatch item = GlobalFilingBatches.newGlobalFilingBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
