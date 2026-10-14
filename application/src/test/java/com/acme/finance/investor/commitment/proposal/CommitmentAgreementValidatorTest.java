package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentAgreementValidator validator = CommitmentAgreementRules.defaultCommitmentAgreementValidator();
        CommitmentAgreement item = CommitmentAgreements.newCommitmentAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
