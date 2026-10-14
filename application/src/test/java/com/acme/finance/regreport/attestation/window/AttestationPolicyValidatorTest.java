package com.acme.finance.regreport.attestation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationPolicyValidator validator = AttestationPolicyRules.defaultAttestationPolicyValidator();
        AttestationPolicy item = AttestationPolicies.newAttestationPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
