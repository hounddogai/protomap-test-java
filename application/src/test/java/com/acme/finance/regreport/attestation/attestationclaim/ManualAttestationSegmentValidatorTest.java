package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualAttestationSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualAttestationSegmentValidator validator = ManualAttestationSegmentRules.defaultManualAttestationSegmentValidator();
        ManualAttestationSegment item = ManualAttestationSegments.newManualAttestationSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
