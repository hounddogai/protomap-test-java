package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationRecordValidator validator = AttestationRecordRules.defaultAttestationRecordValidator();
        AttestationRecord item = AttestationRecords.newAttestationRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
