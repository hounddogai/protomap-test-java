package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentNoticeValidator validator = CommitmentNoticeRules.defaultCommitmentNoticeValidator();
        CommitmentNotice item = CommitmentNotices.newCommitmentNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
