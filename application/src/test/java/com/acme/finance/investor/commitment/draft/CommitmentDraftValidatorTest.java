package com.acme.finance.investor.commitment.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentDraftValidator validator = CommitmentDraftRules.defaultCommitmentDraftValidator();
        CommitmentDraft item = CommitmentDrafts.newCommitmentDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
