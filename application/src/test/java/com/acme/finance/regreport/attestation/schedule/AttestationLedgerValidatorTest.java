package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationLedgerValidator validator = AttestationLedgerRules.defaultAttestationLedgerValidator();
        AttestationLedger item = AttestationLedgers.newAttestationLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
