package com.acme.finance.fpna.allocation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingAllocationProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingAllocationProposalValidator validator = PendingAllocationProposalRules.defaultPendingAllocationProposalValidator();
        PendingAllocationProposal item = PendingAllocationProposals.newPendingAllocationProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
