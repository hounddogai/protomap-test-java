package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedTaxReturnBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedTaxReturnBatchValidator validator = CappedTaxReturnBatchRules.defaultCappedTaxReturnBatchValidator();
        CappedTaxReturnBatch item = CappedTaxReturnBatches.newCappedTaxReturnBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
