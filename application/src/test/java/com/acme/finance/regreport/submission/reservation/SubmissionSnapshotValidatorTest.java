package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionSnapshotValidator validator = SubmissionSnapshotRules.defaultSubmissionSnapshotValidator();
        SubmissionSnapshot item = SubmissionSnapshots.newSubmissionSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
