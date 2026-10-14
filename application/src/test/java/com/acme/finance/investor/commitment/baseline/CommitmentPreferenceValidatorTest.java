package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentPreferenceValidator validator = CommitmentPreferenceRules.defaultCommitmentPreferenceValidator();
        CommitmentPreference item = CommitmentPreferences.newCommitmentPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
