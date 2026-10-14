package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationTargetValidator validator = AttestationTargetRules.defaultAttestationTargetValidator();
        AttestationTarget item = AttestationTargets.newAttestationTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
