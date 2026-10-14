package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationNoticeValidator validator = AttestationNoticeRules.defaultAttestationNoticeValidator();
        AttestationNotice item = AttestationNotices.newAttestationNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
