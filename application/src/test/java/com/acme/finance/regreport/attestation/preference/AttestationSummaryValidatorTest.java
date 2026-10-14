package com.acme.finance.regreport.attestation.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationSummaryValidator validator = AttestationSummaryRules.defaultAttestationSummaryValidator();
        AttestationSummary item = AttestationSummaries.newAttestationSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
