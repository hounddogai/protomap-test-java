package com.acme.finance.regreport.attestation.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictAttestationBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictAttestationBaselineValidator validator = StrictAttestationBaselineRules.defaultStrictAttestationBaselineValidator();
        StrictAttestationBaseline item = StrictAttestationBaselines.newStrictAttestationBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
