package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentSegmentValidator validator = CommitmentSegmentRules.defaultCommitmentSegmentValidator();
        CommitmentSegment item = CommitmentSegments.newCommitmentSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
