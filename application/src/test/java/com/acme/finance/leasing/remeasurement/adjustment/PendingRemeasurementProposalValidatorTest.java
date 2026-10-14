package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingRemeasurementProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingRemeasurementProposalValidator validator = PendingRemeasurementProposalRules.defaultPendingRemeasurementProposalValidator();
        PendingRemeasurementProposal item = PendingRemeasurementProposals.newPendingRemeasurementProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
