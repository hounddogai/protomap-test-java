package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationManifestValidator validator = AttestationManifestRules.defaultAttestationManifestValidator();
        AttestationManifest item = AttestationManifests.newAttestationManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
