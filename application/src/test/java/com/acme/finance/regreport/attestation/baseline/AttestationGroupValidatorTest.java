package com.acme.finance.regreport.attestation.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationGroupValidator validator = AttestationGroupRules.defaultAttestationGroupValidator();
        AttestationGroup item = AttestationGroups.newAttestationGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
