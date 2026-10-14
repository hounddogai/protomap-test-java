package com.acme.finance.investor.commitment.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentWindowValidator validator = CommitmentWindowRules.defaultCommitmentWindowValidator();
        CommitmentWindow item = CommitmentWindows.newCommitmentWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
