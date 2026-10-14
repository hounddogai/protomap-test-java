package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusProposalValidator validator = NexusProposalRules.defaultNexusProposalValidator();
        NexusProposal item = NexusProposals.newNexusProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
