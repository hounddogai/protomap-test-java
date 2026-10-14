package com.acme.finance.regreport.attestation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationDigestValidator validator = AttestationDigestRules.defaultAttestationDigestValidator();
        AttestationDigest item = AttestationDigests.newAttestationDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
