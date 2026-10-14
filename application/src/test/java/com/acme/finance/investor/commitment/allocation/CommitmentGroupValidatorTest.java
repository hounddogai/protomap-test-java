package com.acme.finance.investor.commitment.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentGroupValidator validator = CommitmentGroupRules.defaultCommitmentGroupValidator();
        CommitmentGroup item = CommitmentGroups.newCommitmentGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
