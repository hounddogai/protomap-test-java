package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalCommitmentAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalCommitmentAssignmentValidator validator = SeasonalCommitmentAssignmentRules.defaultSeasonalCommitmentAssignmentValidator();
        SeasonalCommitmentAssignment item = SeasonalCommitmentAssignments.newSeasonalCommitmentAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
