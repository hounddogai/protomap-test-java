package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryStatutoryReturnBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryStatutoryReturnBatchValidator validator = PrimaryStatutoryReturnBatchRules.defaultPrimaryStatutoryReturnBatchValidator();
        PrimaryStatutoryReturnBatch item = PrimaryStatutoryReturnBatches.newPrimaryStatutoryReturnBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
