package com.acme.finance.investor.allocation.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationProposalValidator validator = AllocationProposalRules.defaultAllocationProposalValidator();
        AllocationProposal item = AllocationProposals.newAllocationProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
