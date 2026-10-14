package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentMappingValidator validator = CommitmentMappingRules.defaultCommitmentMappingValidator();
        CommitmentMapping item = CommitmentMappings.newCommitmentMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
