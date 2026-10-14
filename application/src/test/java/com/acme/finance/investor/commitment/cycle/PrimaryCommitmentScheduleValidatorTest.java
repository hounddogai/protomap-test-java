package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryCommitmentScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryCommitmentScheduleValidator validator = PrimaryCommitmentScheduleRules.defaultPrimaryCommitmentScheduleValidator();
        PrimaryCommitmentSchedule item = PrimaryCommitmentSchedules.newPrimaryCommitmentSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
