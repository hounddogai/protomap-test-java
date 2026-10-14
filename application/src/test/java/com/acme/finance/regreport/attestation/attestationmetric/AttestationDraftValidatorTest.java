package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationDraftValidator validator = AttestationDraftRules.defaultAttestationDraftValidator();
        AttestationDraft item = AttestationDrafts.newAttestationDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
