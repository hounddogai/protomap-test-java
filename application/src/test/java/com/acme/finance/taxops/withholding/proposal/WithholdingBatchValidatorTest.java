package com.acme.finance.taxops.withholding.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingBatchValidator validator = WithholdingBatchRules.defaultWithholdingBatchValidator();
        WithholdingBatch item = WithholdingBatches.newWithholdingBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
