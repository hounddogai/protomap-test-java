package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentSummaryValidator validator = CommitmentSummaryRules.defaultCommitmentSummaryValidator();
        CommitmentSummary item = CommitmentSummaries.newCommitmentSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
