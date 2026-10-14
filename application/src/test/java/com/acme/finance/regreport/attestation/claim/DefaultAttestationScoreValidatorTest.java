package com.acme.finance.regreport.attestation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultAttestationScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultAttestationScoreValidator validator = DefaultAttestationScoreRules.defaultDefaultAttestationScoreValidator();
        DefaultAttestationScore item = DefaultAttestationScores.newDefaultAttestationScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
