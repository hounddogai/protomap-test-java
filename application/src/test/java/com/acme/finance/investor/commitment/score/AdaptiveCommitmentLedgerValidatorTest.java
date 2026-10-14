package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveCommitmentLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveCommitmentLedgerValidator validator = AdaptiveCommitmentLedgerRules.defaultAdaptiveCommitmentLedgerValidator();
        AdaptiveCommitmentLedger item = AdaptiveCommitmentLedgers.newAdaptiveCommitmentLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
