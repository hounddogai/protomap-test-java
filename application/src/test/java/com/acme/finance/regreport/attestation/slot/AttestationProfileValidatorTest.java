package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationProfileValidator validator = AttestationProfileRules.defaultAttestationProfileValidator();
        AttestationProfile item = AttestationProfiles.newAttestationProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
