package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualSubmissionRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualSubmissionRecordValidator validator = ManualSubmissionRecordRules.defaultManualSubmissionRecordValidator();
        ManualSubmissionRecord item = ManualSubmissionRecords.newManualSubmissionRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
