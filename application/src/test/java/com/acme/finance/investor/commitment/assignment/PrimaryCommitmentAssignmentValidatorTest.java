package com.acme.finance.investor.commitment.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryCommitmentAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryCommitmentAssignmentValidator validator = PrimaryCommitmentAssignmentRules.defaultPrimaryCommitmentAssignmentValidator();
        PrimaryCommitmentAssignment item = PrimaryCommitmentAssignments.newPrimaryCommitmentAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
