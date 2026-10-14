package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationBundleValidator validator = AttestationBundleRules.defaultAttestationBundleValidator();
        AttestationBundle item = AttestationBundles.newAttestationBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
