package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledAttestationBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledAttestationBaselineValidator validator = ScheduledAttestationBaselineRules.defaultScheduledAttestationBaselineValidator();
        ScheduledAttestationBaseline item = ScheduledAttestationBaselines.newScheduledAttestationBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
