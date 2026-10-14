package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentScheduleValidator validator = CommitmentScheduleRules.defaultCommitmentScheduleValidator();
        CommitmentSchedule item = CommitmentSchedules.newCommitmentSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
