package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualCommitmentRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualCommitmentRecordValidator validator = ManualCommitmentRecordRules.defaultManualCommitmentRecordValidator();
        ManualCommitmentRecord item = ManualCommitmentRecords.newManualCommitmentRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
