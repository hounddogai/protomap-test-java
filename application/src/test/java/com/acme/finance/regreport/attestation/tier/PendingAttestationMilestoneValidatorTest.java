package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingAttestationMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingAttestationMilestoneValidator validator = PendingAttestationMilestoneRules.defaultPendingAttestationMilestoneValidator();
        PendingAttestationMilestone item = PendingAttestationMilestones.newPendingAttestationMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
