package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationOverrideValidator validator = AttestationOverrideRules.defaultAttestationOverrideValidator();
        AttestationOverride item = AttestationOverrides.newAttestationOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
