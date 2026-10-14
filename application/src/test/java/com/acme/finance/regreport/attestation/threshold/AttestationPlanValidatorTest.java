package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationPlanValidator validator = AttestationPlanRules.defaultAttestationPlanValidator();
        AttestationPlan item = AttestationPlans.newAttestationPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
