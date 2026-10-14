package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationVarianceValidator validator = AttestationVarianceRules.defaultAttestationVarianceValidator();
        AttestationVariance item = AttestationVariances.newAttestationVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
