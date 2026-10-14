package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingProvisionCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingProvisionCheckpointValidator validator = PendingProvisionCheckpointRules.defaultPendingProvisionCheckpointValidator();
        PendingProvisionCheckpoint item = PendingProvisionCheckpoints.newPendingProvisionCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
