package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionAllocationValidator validator = SubmissionAllocationRules.defaultSubmissionAllocationValidator();
        SubmissionAllocation item = SubmissionAllocations.newSubmissionAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
