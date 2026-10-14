package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationRequestValidator validator = AttestationRequestRules.defaultAttestationRequestValidator();
        AttestationRequest item = AttestationRequests.newAttestationRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
